package com.vzla.travel.pms.qloapps.mcp.model.api.response

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class CartCreationResponse(
    val cart: Cart? = null
) {
    data class Cart(
        val id: String? = null,
        @field:JsonProperty("id_currency")
        val idCurrency: String? = null,
        @field:JsonProperty("id_customer")
        val idCustomer: String? = null,
        @field:JsonProperty("id_guest")
        val idGuest: String? = null,
        @field:JsonProperty("id_lang")
        val idLang: String? = null,
        @field:JsonProperty("id_address_delivery")
        val idAddressDelivery: String? = null,
        @field:JsonProperty("id_address_invoice")
        val idAddressInvoice: String? = null,
        @field:JsonProperty("secure_key")
        val secureKey: String? = null,
        @field:JsonProperty("is_advance_payment")
        val isAdvancePayment: String? = null,
        @field:JsonProperty("date_add")
        val dateAdd: LocalDateTime? = null,
        @field:JsonProperty("date_upd")
        val dateUpd: LocalDateTime? = null,
        val associations: Associations? = null
    )

    data class Associations(
        @field:JsonProperty("cart_bookings")
        val cartBookings: List<CartBooking>? = null
    )

    data class CartBooking(
        @field:JsonProperty("id_hotel")
        val idHotel: String? = null,
        @field:JsonProperty("id_product")
        val idProduct: String? = null,
        @field:JsonProperty("date_from")
        val dateFrom: LocalDateTime? = null,
        @field:JsonProperty("date_to")
        val dateTo: LocalDateTime? = null
    )
}