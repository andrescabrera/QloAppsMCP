package com.vzla.travel.pms.qloapps.mcp.model.flow

import java.time.LocalDate

data class AvailabilitySearchRequest(
    val hotelId: Int? = null, // Optional - if null, search all hotels
    val dateFrom: LocalDate,
    val dateTo: LocalDate,
    val numAdults: Int,
    val numChildren: Int = 0,
    val city: String? = null, // Optional location filter
    val maxPrice: Double? = null, // Optional price filter
    val minPrice: Double? = null  // Optional price filter
)