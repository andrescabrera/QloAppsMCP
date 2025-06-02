package com.vzla.travel.pms.qloapps.mcp.service

import com.vzla.travel.pms.qloapps.mcp.model.flow.AvailabilitySearchRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.RoomAvailabilityRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.AvailabilitySearchResponse
import com.vzla.travel.pms.qloapps.mcp.model.api.response.RoomAvailabilityResponse
import reactor.core.publisher.Mono

interface QloAppsAvailabilityService {
    fun checkRoomAvailability(request: RoomAvailabilityRequest): Mono<RoomAvailabilityResponse>
    fun searchAvailability(searchRequest: AvailabilitySearchRequest): Mono<AvailabilitySearchResponse>
}