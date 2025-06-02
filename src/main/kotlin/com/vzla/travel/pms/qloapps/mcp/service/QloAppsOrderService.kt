package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.api.request.OrderFinalizationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.OrderFinalizationResponse
import reactor.core.publisher.Mono

interface QloAppsOrderService {
    fun finalizeOrder(request: OrderFinalizationRequest): Mono<OrderFinalizationResponse>
}