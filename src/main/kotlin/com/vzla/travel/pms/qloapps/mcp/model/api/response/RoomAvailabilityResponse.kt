package com.vzla.travel.pms.qloapps.mcp.model.api.response

import com.fasterxml.jackson.annotation.JsonProperty
// Although it's a JSON response, sometimes @JacksonXmlRootElement is used for consistency
// with XML requests if the same model might be used for both, but typically not needed for JSON
// import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement

// @JacksonXmlRootElement(localName = "qloapps") // Not strictly needed for JSON response
data class RoomAvailabilityResponse(
    @field:JsonProperty("hotel_aris")
    val hotelAris: List<HotelAri>? = null
) {
    data class HotelAri(
        @field:JsonProperty("id_hotel")
        val idHotel: String? = null,
        @field:JsonProperty("date_from")
        val dateFrom: String? = null,
        @field:JsonProperty("date_to")
        val dateTo: String? = null,
        val currency: String? = null,
        @field:JsonProperty("total_rooms")
        val totalRooms: Int? = null,
        @field:JsonProperty("room_types")
        val roomTypes: List<RoomType>? = null,
        @field:JsonProperty("total_available_rooms")
        val totalAvailableRooms: Int? = null,
        @field:JsonProperty("total_unavailable_rooms")
        val totalUnavailableRooms: Int? = null,
        @field:JsonProperty("total_booked_rooms")
        val totalBookedRooms: Int? = null
    )

    data class RoomType(
        @field:JsonProperty("id_room_type")
        val idRoomType: String? = null,
        @field:JsonProperty("base_price")
        val basePrice: Double? = null,
        @field:JsonProperty("base_price_with_tax")
        val basePriceWithTax: Double? = null,
        @field:JsonProperty("total_price")
        val totalPrice: Double? = null,
        @field:JsonProperty("total_price_with_tax")
        val totalPriceWithTax: Double? = null,
        val name: String? = null,
        val rooms: Rooms? = null
    )

    data class Rooms(
        val available: Map<String, RoomDetail>? = null,
        val booked: Map<String, RoomDetail>? = null,
        val unavailable: List<Any>? = null // Can be empty or contain details if applicable
    )

    data class RoomDetail(
        @field:JsonProperty("id_room")
        val idRoom: String? = null,
        @field:JsonProperty("room_num")
        val roomNum: String? = null
    )
}