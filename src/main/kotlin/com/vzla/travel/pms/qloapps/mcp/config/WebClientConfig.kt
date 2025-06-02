package com.vzla.travel.pms.qloapps.mcp.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.http.codec.json.Jackson2JsonDecoder
import org.springframework.http.codec.json.Jackson2JsonEncoder
import org.springframework.http.codec.xml.Jaxb2XmlDecoder
import org.springframework.http.codec.xml.Jaxb2XmlEncoder
import org.springframework.web.reactive.function.client.ExchangeStrategies
import org.springframework.web.reactive.function.client.WebClient
import reactor.netty.http.client.HttpClient
import java.time.Duration
import java.util.Base64

@Configuration
class WebClientConfig {

    @Value("\${qloapps.api.baseUrl}")
    private lateinit var baseUrl: String

    @Value("\${qloapps.api.username}")
    private lateinit var username: String

    @Value("\${qloapps.api.password}")
    private lateinit var password: String

    @Primary
    @Bean
    fun webClient(): WebClient {
        return WebClient.builder().build();
    }

    @Bean
    fun qloAppsWebClient(): WebClient {
        // Configure HttpClient for logging and timeouts
        val httpClient = HttpClient.create()
            .responseTimeout(Duration.ofSeconds(10)) // Set a response timeout

        // Configure ExchangeStrategies to handle XML and JSON
        val exchangeStrategies = ExchangeStrategies.builder()
            .codecs { configurer ->
                // Ensure default JSON codecs are explicitly configured
                configurer.defaultCodecs().jackson2JsonEncoder(Jackson2JsonEncoder())
                configurer.defaultCodecs().jackson2JsonDecoder(Jackson2JsonDecoder())

                // Set the specific JAXB XML encoders/decoders using the correct method names
                configurer.defaultCodecs().jaxb2Encoder(Jaxb2XmlEncoder())
                configurer.defaultCodecs().jaxb2Decoder(Jaxb2XmlDecoder())

                // Optional: Increase buffer size if needed for large payloads
                configurer.defaultCodecs().maxInMemorySize(1024 * 1024) // 1MB
            }
            .build()

        val auth = "$username:$password"
        val encodedAuth = Base64.getEncoder().encodeToString(auth.toByteArray())

        return WebClient.builder()
            .baseUrl(baseUrl)
            .defaultHeader(HttpHeaders.AUTHORIZATION, "Basic $encodedAuth")
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE)
            .clientConnector(ReactorClientHttpConnector(httpClient))
            .exchangeStrategies(exchangeStrategies)
            .build()
    }
}