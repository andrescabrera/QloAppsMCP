package com.vzla.travel.pms.qloapps.mcp.model.flow

import java.time.LocalDate

data class BookingRequest(
    val hotelId: Int,
    val dateFrom: LocalDate,
    val dateTo: LocalDate,
    val numAdults: Int,
    val numChildren: Int,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val countryId: Int,
    val stateId: Int,
    val address1: String,
    val city: String,
    val postcode: String,
    val expectedTotalPrice: Double? // To be passed to the order finalization, can be null
)