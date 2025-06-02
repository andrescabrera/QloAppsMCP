package com.vzla.travel.pms.qloapps.mcp

import com.vzla.travel.pms.qloapps.mcp.model.flow.AvailabilitySearchRequest
import com.vzla.travel.pms.qloapps.mcp.model.flow.BookingRequest
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsAvailabilityService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsBookingService
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono
import java.time.LocalDate

@Service
class QloAppsMcpToolsService(
    private val availabilityService: QloAppsAvailabilityService,
    private val bookingFlowService: QloAppsBookingService
) {
    
    @Tool(name = "Search for available hotels and rooms")
    fun searchAvailability(
        @ToolParam(description = "Hotel ID to search") hotelId: Int,
        @ToolParam(description = "Check-in date (YYYY-MM-DD)") checkInDate: String,
        @ToolParam(description = "Check-out date (YYYY-MM-DD)") checkOutDate: String,
        @ToolParam(description = "Number of adults") numAdults: Int = 1,
        @ToolParam(description = "Number of children") numChildren: Int = 0
    ): Mono<String> {
        val request = AvailabilitySearchRequest(
            hotelId = hotelId,
            dateFrom = LocalDate.parse(checkInDate),
            dateTo = LocalDate.parse(checkOutDate),
            numAdults = numAdults,
            numChildren = numChildren
        )

        return availabilityService.searchAvailability(request)
            .map { response ->
                val firstAvailableRoom = response.searchResults?.firstOrNull()?.availableRooms?.firstOrNull()
                firstAvailableRoom?.let {
                    "Available Room: ${it.description}, Total price: ${it.pricing}"
                } ?: "No available rooms found for the selected dates."
            }
    }
    
    @Tool(name = "Create a new hotel booking")
    fun createBooking(
        @ToolParam(description = "Hotel ID") hotelId: Int,
        @ToolParam(description = "Check-in date (YYYY-MM-DD)") checkInDate: String,
        @ToolParam(description = "Check-out date (YYYY-MM-DD)") checkOutDate: String,
        @ToolParam(description = "Number of adults") numAdults: Int,
        @ToolParam(description = "Number of children") numChildren: Int,
        @ToolParam(description = "Guest first name") firstName: String,
        @ToolParam(description = "Guest last name") lastName: String,
        @ToolParam(description = "Guest email") email: String,
        @ToolParam(description = "Guest phone") phone: String,
        @ToolParam(description = "Country ID") countryId: Int,
        @ToolParam(description = "State ID") stateId: Int,
        @ToolParam(description = "Address") address: String,
        @ToolParam(description = "City") city: String,
        @ToolParam(description = "Postal code") postcode: String
    ): Mono<String> {
        val request = BookingRequest(
            hotelId = hotelId,
            dateFrom = LocalDate.parse(checkInDate),
            dateTo = LocalDate.parse(checkOutDate),
            numAdults = numAdults,
            numChildren = numChildren,
            firstName = firstName,
            lastName = lastName,
            email = email,
            phone = phone,
            countryId = countryId,
            stateId = stateId,
            address1 = address,
            city = city,
            postcode = postcode,
            expectedTotalPrice = null
        )
        
        return bookingFlowService.executeBookingFlow(request)
            .map { response -> 
                "Booking created successfully. Booking ID: ${response.orderId}, " +
                "Status: ${response.status}"
            }
    }

    @Tool(description = "Get the current booking status for a given booking ID")
    fun getBookingStatus(
        @ToolParam(description = "Booking ID to check") bookingId: String
    ): String {
        // Implement booking status check
        return "Booking $bookingId is confirmed"
    }
}