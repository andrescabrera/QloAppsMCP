package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.flow.BookingRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.RoomAvailabilityRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.BookingResponse
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomAvailabilityResponse
import reactor.core.publisher.Mono

interface QloAppsBookingService {
    fun executeBookingFlow(bookingRequest: BookingRequest): Mono<BookingResponse>
}