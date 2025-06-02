package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.api.request.CartBookingRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.CartBookingResponse
import reactor.core.publisher.Mono

interface QloAppsCartBookingService {
    fun addRoomBookingToCart(request: CartBookingRequest): Mono<CartBookingResponse>
}