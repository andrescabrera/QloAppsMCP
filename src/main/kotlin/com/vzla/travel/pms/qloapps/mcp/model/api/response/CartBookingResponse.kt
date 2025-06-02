package com.vzla.travel.pms.qloapps.mcp.model.api.response

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class CartBookingResponse(
    val booking: Booking? = null
) {
    data class Booking(
        val id: String? = null,
        @field:JsonProperty("id_hotel")
        val idHotel: String? = null,
        @field:JsonProperty("id_product")
        val idProduct: String? = null,
        @field:JsonProperty("id_room")
        val idRoom: String? = null,
        @field:JsonProperty("id_cart")
        val idCart: String? = null,
        @field:JsonProperty("id_guest")
        val idGuest: String? = null,
        @field:JsonProperty("id_order")
        val idOrder: String? = null,
        @field:JsonProperty("id_customer")
        val idCustomer: String? = null,
        @field:JsonProperty("id_currency")
        val idCurrency: String? = null,
        val quantity: String? = null,
        @field:JsonProperty("booking_type")
        val bookingType: String? = null,
        val comment: String? = null,
        @field:JsonProperty("is_refunded")
        val isRefunded: String? = null,
        @field:JsonProperty("is_back_order")
        val isBackOrder: String? = null,
        @field:JsonProperty("date_from")
        val dateFrom: LocalDateTime? = null,
        @field:JsonProperty("date_to")
        val dateTo: LocalDateTime? = null,
        val adults: String? = null,
        val children: String? = null,
        @field:JsonProperty("child_ages")
        val childAges: String? = null,
        @field:JsonProperty("extra_demands")
        val extraDemands: String? = null,
        @field:JsonProperty("date_add")
        val dateAdd: LocalDateTime? = null,
        @field:JsonProperty("date_upd")
        val dateUpd: LocalDateTime? = null
    )
}