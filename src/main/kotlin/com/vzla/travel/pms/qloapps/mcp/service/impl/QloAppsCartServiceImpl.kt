package com.vzla.travel.pms.qloapps.mcp.service.impl


import com.vzla.travel.pms.qloapps.mcp.model.api.request.CartCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.CartCreationResponse
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsCartService
import com.vzla.travel.pms.qloapps.mcp.util.XmlUtil
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

private val logger: Logger = LoggerFactory.getLogger(QloAppsCartService::class.java) // <--- CHANGED THIS LINE

@Service
class QloAppsCartServiceImpl(
    @Qualifier("qloAppsWebClient") private val qloAppsWebClient: WebClient,
    private val xmlUtil: XmlUtil
) : QloAppsCartService {

    override fun createCart(request: CartCreationRequest): Mono<CartCreationResponse> {
        val xmlBody = xmlUtil.convertToXml(request)
        logger.debug("Creating cart with request: \n$xmlBody")

        return qloAppsWebClient.post()
            .uri("/carts?output_format=JSON")
            .contentType(MediaType.APPLICATION_XML)
            .bodyValue(xmlBody)
            .retrieve()
            .bodyToMono(CartCreationResponse::class.java)
            .doOnSuccess { response -> logger.debug("Cart created successfully with ID: ${response.cart?.id}") }
            .doOnError { e -> logger.error("Error creating cart: ${e.message}", e) }
    }
}