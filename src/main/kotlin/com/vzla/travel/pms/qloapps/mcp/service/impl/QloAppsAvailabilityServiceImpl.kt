package com.vzla.travel.pms.qloapps.mcp.service.impl

import com.vzla.travel.pms.qloapps.mcp.QloappsBookingMcpApplication
import com.vzla.travel.pms.qloapps.mcp.model.flow.AvailabilitySearchRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.RoomAvailabilityRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.AvailabilitySearchResponse
import com.vzla.travel.pms.qloapps.mcp.model.api.response.HotelAvailability
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomAvailabilityResponse
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomAvailabilityStatus
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomCapacity
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomOption
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomPricing
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsAvailabilityService
import com.vzla.travel.pms.qloapps.mcp.util.XmlUtil
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.collections.mapNotNull

private val logger: Logger = LoggerFactory.getLogger(QloappsBookingMcpApplication::class.java)

@Service
class QloAppsAvailabilityServiceImpl(
    @Qualifier("qloAppsWebClient") private val qloAppsWebClient: WebClient,
    private val xmlUtil: XmlUtil
) : QloAppsAvailabilityService {

    override fun checkRoomAvailability(request: RoomAvailabilityRequest): Mono<RoomAvailabilityResponse> {
        val xmlBody = xmlUtil.convertToXml(request)
        logger.debug("Checking room availability with request: \n$xmlBody")

        return qloAppsWebClient.post()
            .uri("/hotel_ari?output_format=JSON")
            .contentType(MediaType.APPLICATION_XML)
            .bodyValue(xmlBody)
            .retrieve()
            .bodyToMono(RoomAvailabilityResponse::class.java)
            .doOnSuccess { response -> logger.debug("Room availability response received.") }
            .doOnError { e -> logger.error("Error checking room availability: ${e.message}", e) }
    }

    override fun searchAvailability(searchRequest: AvailabilitySearchRequest): Mono<AvailabilitySearchResponse> {
        val dateFromStr = searchRequest.dateFrom.format(DateTimeFormatter.ISO_LOCAL_DATE)
        val dateToStr = searchRequest.dateTo.format(DateTimeFormatter.ISO_LOCAL_DATE)

        return checkRoomAvailability(
            RoomAvailabilityRequest(
                hotelAri = RoomAvailabilityRequest.HotelAri(
                    idHotel = searchRequest.hotelId!!,
                    dateFrom = dateFromStr,
                    dateTo = dateToStr,
                    getAvailableRooms = 1,
                    getBookedRooms = 0, // Not needed for search
                    getPartialAvailableRooms = 1,
                    getUnavailableRooms = 0, // Not needed for search
                    dateWiseBreakdown = 1,
                    associations = RoomAvailabilityRequest.Associations(
                        roomOccupancies = RoomAvailabilityRequest.RoomOccupancies(
                            roomOccupancy = RoomAvailabilityRequest.RoomOccupancy(
                                adults = searchRequest.numAdults,
                                children = searchRequest.numChildren
                            )
                        )
                    ),
                    getIsAdvancePayment = 1
                )
            )
        )
            .map { availabilityRes ->
                // Transform QloApps response to search response
                val hotelAvailabilities = availabilityRes.hotelAris?.mapNotNull { hotelAri ->
                    val availableRoomTypes = hotelAri.roomTypes?.filter { roomType ->
                        // Apply filters based on available data
                        val hasAvailableRooms = roomType.rooms?.available?.isNotEmpty() == true
                        
                        val priceFilter = (searchRequest.maxPrice?.let { max ->
                            (roomType.totalPriceWithTax ?: 0.0) <= max
                        } ?: true) && (searchRequest.minPrice?.let { min ->
                            (roomType.totalPriceWithTax ?: 0.0) >= min
                        } ?: true)

                        hasAvailableRooms && priceFilter
                    }?.map { roomType ->
                        // Transform to RoomOption
                        val totalNights = ChronoUnit.DAYS.between(searchRequest.dateFrom, searchRequest.dateTo).toInt()
                        val pricePerNight = if (totalNights > 0) {
                            (roomType.totalPriceWithTax ?: 0.0) / totalNights
                        } else {
                            roomType.totalPriceWithTax ?: 0.0 // Same day booking
                        }

                        val availableCount = roomType.rooms?.available?.size ?: 0

                        RoomOption(
                            roomTypeId = roomType.idRoomType ?: "",
                            roomTypeName = roomType.name ?: "Standard Room",
                            capacity = RoomCapacity(
                                maxAdults = searchRequest.numAdults, // Use search request values as defaults
                                maxChildren = searchRequest.numChildren,
                                maxGuests = searchRequest.numAdults + searchRequest.numChildren
                            ),
                            pricing = RoomPricing(
                                basePrice = roomType.basePrice ?: 0.0,
                                totalPrice = roomType.totalPrice ?: 0.0,
                                totalPriceWithTax = roomType.totalPriceWithTax ?: 0.0,
                                pricePerNight = pricePerNight,
                                totalNights = totalNights,
                                isAdvancePaymentRequired = false // Default to false as this info isn't in the response
                            ),
                            availability = RoomAvailabilityStatus(
                                isAvailable = true,
                                availableCount = availableCount,
                                dateFrom = searchRequest.dateFrom,
                                dateTo = searchRequest.dateTo
                            )
                        )
                    } ?: emptyList()

                    if (availableRoomTypes.isNotEmpty()) {
                        HotelAvailability(
                            hotelId = hotelAri.idHotel?.toIntOrNull() ?: 0,
                            hotelName = "Hotel ${hotelAri.idHotel}", // Use ID as name since name isn't in response
                            city = null, // Not available in response
                            availableRooms = availableRoomTypes,
                            totalResults = availableRoomTypes.size
                        )
                    } else null
                } ?: emptyList()

                AvailabilitySearchResponse(
                    status = "SUCCESS",
                    searchResults = hotelAvailabilities
                )
            }
            .onErrorResume { error ->
                logger.error("Availability search failed: ${error.message}", error)
                Mono.just(
                    AvailabilitySearchResponse(
                        status = "FAILED",
                        message = "Search failed: ${error.message}"
                    )
                )
            }
    }
}