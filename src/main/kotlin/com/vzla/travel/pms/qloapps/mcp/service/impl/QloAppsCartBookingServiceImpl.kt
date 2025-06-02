package com.vzla.travel.pms.qloapps.mcp.service.impl

import com.vzla.travel.pms.qloapps.mcp.QloappsBookingMcpApplication
import com.vzla.travel.pms.qloapps.mcp.model.api.request.CartBookingRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.CartBookingResponse
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsCartBookingService
import com.vzla.travel.pms.qloapps.mcp.util.XmlUtil
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

private val logger: Logger = LoggerFactory.getLogger(QloappsBookingMcpApplication::class.java) // <--- CHANGED THIS LINE

@Service
class QloAppsCartBookingServiceImpl(
    @Qualifier("qloAppsWebClient") private val qloAppsWebClient: WebClient,
    private val xmlUtil: XmlUtil
) : QloAppsCartBookingService {

    override fun addRoomBookingToCart(request: CartBookingRequest): Mono<CartBookingResponse> {
        val xmlBody = xmlUtil.convertToXml(request)
        logger.debug("Adding room booking to cart with request: \n$xmlBody")

        return qloAppsWebClient.post()
            .uri("/cart_bookings?output_format=JSON")
            .contentType(MediaType.APPLICATION_XML)
            .bodyValue(xmlBody)
            .retrieve()
            .bodyToMono(CartBookingResponse::class.java)
            .doOnSuccess { response -> logger.debug("Room booking added to cart successfully with ID: ${response.booking?.id}") }
            .doOnError { e -> logger.error("Error adding room booking to cart: ${e.message}", e) }
    }
}