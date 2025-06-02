package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.api.request.CustomerCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.CustomerCreationResponse
import reactor.core.publisher.Mono

interface QloAppsCustomerService {
    fun createCustomer(request: CustomerCreationRequest): Mono<CustomerCreationResponse>
}