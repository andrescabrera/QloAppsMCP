package com.vzla.travel.pms.qloapps.mcp.model.api.request

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement
import com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation

@NoArgAnnotation
@JacksonXmlRootElement(localName = "qloapps")
data class CartBookingRequest(
    @field:JacksonXmlProperty(localName = "cart_booking")
    val cartBooking: CartBooking? = null
) {
    data class CartBooking(
        @field:JacksonXmlProperty(localName = "id_cart")
        val idCart: String? = null,
        @field:JacksonXmlProperty(localName = "id_room_type")
        val idRoomType: String? = null,
        @field:JacksonXmlProperty(localName = "id_hotel")
        val idHotel: String? = null,
        val quantity: Int? = null,
        @field:JacksonXmlProperty(localName = "date_from")
        val dateFrom: String? = null,
        @field:JacksonXmlProperty(localName = "date_to")
        val dateTo: String? = null,
        val adults: Int? = null,
        val children: Int? = null
    )
}