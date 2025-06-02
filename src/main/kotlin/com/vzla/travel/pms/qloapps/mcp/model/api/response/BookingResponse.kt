package com.vzla.travel.pms.qloapps.mcp.model.api.response

data class BookingResponse(
    val status: String,
    val message: String,
    val orderId: String? = null,
    val customerId: String? = null,
    val cartId: String? = null,
    val roomTypeIdBooked: String? = null
)