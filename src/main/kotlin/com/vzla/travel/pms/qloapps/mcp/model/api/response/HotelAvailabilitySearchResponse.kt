package com.vzla.travel.pms.qloapps.mcp.model.api.response

import java.time.LocalDate

data class AvailabilitySearchResponse(
    val status: String,
    val message: String? = null,
    val searchResults: List<HotelAvailability>? = null
)

data class HotelAvailability(
    val hotelId: Int,
    val hotelName: String,
    val city: String? = null,
    val availableRooms: List<RoomOption>,
    val totalResults: Int
)

data class RoomOption(
    val roomTypeId: String,
    val roomTypeName: String,
    val description: String? = null,
    val capacity: RoomCapacity,
    val pricing: RoomPricing,
    val availability: RoomAvailabilityStatus,
    val amenities: List<String>? = null
)

data class RoomCapacity(
    val maxAdults: Int,
    val maxChildren: Int,
    val maxGuests: Int
)

data class RoomPricing(
    val basePrice: Double,
    val totalPrice: Double,
    val totalPriceWithTax: Double,
    val currency: String = "USD",
    val pricePerNight: Double,
    val totalNights: Int,
    val taxAmount: Double? = null,
    val isAdvancePaymentRequired: Boolean = false
)

data class RoomAvailabilityStatus(
    val isAvailable: Boolean,
    val availableCount: Int,
    val dateFrom: LocalDate,
    val dateTo: LocalDate
)