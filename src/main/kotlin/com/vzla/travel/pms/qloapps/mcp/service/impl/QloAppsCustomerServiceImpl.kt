package com.vzla.travel.pms.qloapps.mcp.service.impl

import com.vzla.travel.pms.qloapps.mcp.model.api.request.CustomerCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.CustomerCreationResponse
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsCustomerService
import com.vzla.travel.pms.qloapps.mcp.util.XmlUtil
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

private val logger: Logger = LoggerFactory.getLogger(QloAppsCustomerServiceImpl::class.java) // <--- CHANGED THIS LINE

@Service
class QloAppsCustomerServiceImpl(
    @Qualifier("qloAppsWebClient") private val qloAppsWebClient: WebClient,
    private val xmlUtil: XmlUtil
) : QloAppsCustomerService {

    override fun createCustomer(request: CustomerCreationRequest): Mono<CustomerCreationResponse> {
        val xmlBody = xmlUtil.convertToXml(request)
        logger.debug("Creating customer with request: \n$xmlBody")

        return qloAppsWebClient.post()
            .uri("/customers?output_format=JSON")
            .contentType(MediaType.APPLICATION_XML)
            .bodyValue(xmlBody)
            .retrieve()
            .bodyToMono(CustomerCreationResponse::class.java)
            .doOnSuccess { response -> logger.debug("Customer created successfully with ID: ${response.customer?.id}") }
            .doOnError { e -> logger.error("Error creating customer: ${e.message}", e) }
    }
}