package com.vzla.travel.pms.qloapps.mcp

import com.vzla.travel.pms.qloapps.mcp.model.api.response.AvailabilitySearchResponse
import com.vzla.travel.pms.qloapps.mcp.model.api.response.BookingResponse
import com.vzla.travel.pms.qloapps.mcp.model.flow.AvailabilitySearchRequest
import com.vzla.travel.pms.qloapps.mcp.model.flow.BookingRequest
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsAvailabilityService
import com.vzla.travel.pms.qloapps.mcp.service.impl.QloAppsBookingFlowServiceImpl
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.ai.tool.method.MethodToolCallbackProvider
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono


private val logger: Logger = LoggerFactory.getLogger(QloappsBookingMcpApplication::class.java)

@SpringBootApplication
@RestController
//@RequestMapping("/api")
class QloappsBookingMcpApplication(
	private val bookingFlowService: QloAppsBookingFlowServiceImpl,
	private val availabilityService: QloAppsAvailabilityService
) {
	
	@PostMapping("/search/availability")
	fun searchAvailability(@RequestBody request: AvailabilitySearchRequest): Mono<AvailabilitySearchResponse> {
		logger.info("Received availability search request: $request")
		return availabilityService.searchAvailability(request)
	}
	
	@PostMapping("/booking/execute")
	fun executeBooking(@RequestBody request: BookingRequest): Mono<BookingResponse> {
		logger.info("Received booking request: $request")
		return bookingFlowService.executeBookingFlow(request)
	}

	@Bean
	fun qloappsToolsProvider(qloAppsMcpToolsService: QloAppsMcpToolsService): ToolCallbackProvider {
		return MethodToolCallbackProvider.builder().toolObjects(qloAppsMcpToolsService).build()
	}
}

fun main(args: Array<String>) {
	runApplication<QloappsBookingMcpApplication>(*args)
}