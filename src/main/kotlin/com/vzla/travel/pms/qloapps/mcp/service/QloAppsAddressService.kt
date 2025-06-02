package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.api.request.AddressCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.AddressCreationResponse
import reactor.core.publisher.Mono

interface QloAppsAddressService {
    fun createAddress(request: AddressCreationRequest): Mono<AddressCreationResponse>
}