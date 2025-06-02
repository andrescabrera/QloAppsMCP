package com.vzla.travel.pms.qloapps.mcp.model.api.request

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement
import com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation

@NoArgAnnotation
@JacksonXmlRootElement(localName = "qloapps")
data class CustomerCreationRequest(
    @field:JacksonXmlProperty(localName = "customer")
    val customer: Customer? = null
) {
    data class Customer(
        val firstname: String? = null,
        val lastname: String? = null,
        val email: String? = null,
        val passwd: String? = null,
        val active: Int? = null,
        @field:JacksonXmlProperty(localName = "id_shop")
        val idShop: Int? = null,
        @field:JacksonXmlProperty(localName = "id_gender")
        val idGender: Int? = null,
        val phone: String? = null,
        val newsletter: Int? = null,
        val optin: Int? = null,
        @field:JacksonXmlProperty(localName = "id_default_group")
        val idDefaultGroup: Int? = null
    )
}