package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.api.request.CartCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.CartCreationResponse
import reactor.core.publisher.Mono

interface QloAppsCartService {
    fun createCart(request: CartCreationRequest): Mono<CartCreationResponse>
}