package com.vzla.travel.pms.qloapps.mcp.service.impl

import com.vzla.travel.pms.qloapps.mcp.model.api.request.OrderFinalizationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.OrderFinalizationResponse
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsOrderService
import com.vzla.travel.pms.qloapps.mcp.util.XmlUtil
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

private val logger: Logger = LoggerFactory.getLogger(QloAppsOrderServiceImpl::class.java) // <--- CHANGED THIS LINE

@Service
class QloAppsOrderServiceImpl(
    @Qualifier("qloAppsWebClient") private val qloAppsWebClient: WebClient,
    private val xmlUtil: XmlUtil
) : QloAppsOrderService {

    override fun finalizeOrder(request: OrderFinalizationRequest): Mono<OrderFinalizationResponse> {
        val xmlBody = xmlUtil.convertToXml(request)
        logger.debug("Finalizing order with request: \n$xmlBody")

        return qloAppsWebClient.post()
            .uri("/orders")
            .contentType(MediaType.APPLICATION_XML)
            .bodyValue(xmlBody)
            .retrieve()
            .bodyToMono(OrderFinalizationResponse::class.java)
            .doOnSuccess { response -> logger.debug("Order finalized successfully with ID: ${response.order?.id}") }
            .doOnError { e -> logger.error("Error finalizing order: ${e.message}", e) }
    }
}