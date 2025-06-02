package com.vzla.travel.pms.qloapps.mcp.service.impl

import com.vzla.travel.pms.qloapps.mcp.model.api.request.AddressCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.AddressCreationResponse
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsAddressService
import com.vzla.travel.pms.qloapps.mcp.util.XmlUtil
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

private val logger: Logger = LoggerFactory.getLogger(QloAppsAddressServiceImpl::class.java) // <--- CHANGED THIS LINE

@Service
class QloAppsAddressServiceImpl(
    @Qualifier("qloAppsWebClient") private val qloAppsWebClient: WebClient,
    private val xmlUtil: XmlUtil
) : QloAppsAddressService {

    override fun createAddress(request: AddressCreationRequest): Mono<AddressCreationResponse> {
        val xmlBody = xmlUtil.convertToXml(request)
        logger.debug("Creating address with request: \n$xmlBody")

        return qloAppsWebClient.post()
            .uri("/addresses?output_format=JSON")
            .contentType(MediaType.APPLICATION_XML)
            .bodyValue(xmlBody)
            .retrieve()
            .bodyToMono(AddressCreationResponse::class.java)
            .doOnSuccess { response -> logger.debug("Address created successfully with ID: ${response.address?.id}") }
            .doOnError { e -> logger.error("Error creating address: ${e.message}", e) }
    }
}