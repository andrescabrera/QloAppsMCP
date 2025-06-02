package com.vzla.travel.pms.qloapps.mcp.model.api.request

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement
import com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation

@NoArgAnnotation
@JacksonXmlRootElement(localName = "qloapps")
data class CartCreationRequest(
    @field:JacksonXmlProperty(localName = "cart")
    val cart: Cart? = null
) {
    data class Cart(
        @field:JacksonXmlProperty(localName = "id_currency")
        val idCurrency: String? = null,
        @field:JacksonXmlProperty(localName = "id_customer")
        val idCustomer: String? = null, // Added id_customer here based on Postman example and flow
        @field:JacksonXmlProperty(localName = "id_guest")
        val idGuest: String? = null,
        @field:JacksonXmlProperty(localName = "id_lang")
        val idLang: String? = null,
        @field:JacksonXmlProperty(localName = "id_address_delivery")
        val idAddressDelivery: String? = null,
        @field:JacksonXmlProperty(localName = "id_address_invoice")
        val idAddressInvoice: String? = null,
        @field:JacksonXmlProperty(localName = "secure_key")
        val secureKey: String? = null,
        @field:JacksonXmlProperty(localName = "is_advance_payment")
        val isAdvancePayment: String? = null,
        @field:JacksonXmlProperty(localName = "date_add")
        val dateAdd: String? = null,
        @field:JacksonXmlProperty(localName = "date_upd")
        val dateUpd: String? = null,
        @field:JacksonXmlProperty(localName = "associations")
        val associations: Associations? = null
    )

    data class Associations(
        @field:JacksonXmlProperty(localName = "cart_bookings")
        @field:JacksonXmlElementWrapper(useWrapping = false) // Important for lists within XML where the wrapper element isn't needed
        val cartBookings: List<Booking>? = null
    )

    data class Booking(
        @field:JacksonXmlProperty(localName = "id_hotel")
        val idHotel: String? = null,
        @field:JacksonXmlProperty(localName = "id_product")
        val idProduct: String? = null, // This is id_room_type
        @field:JacksonXmlProperty(localName = "date_from")
        val dateFrom: String? = null,
        @field:JacksonXmlProperty(localName = "date_to")
        val dateTo: String? = null
    )
}