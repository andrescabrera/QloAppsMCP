package com.vzla.travel.pms.qloapps.mcp.model.api.request

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement
import com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation

@NoArgAnnotation
@JacksonXmlRootElement(localName = "qloapps")
data class AddressCreationRequest(
    @field:JacksonXmlProperty(localName = "address")
    val address: Address? = null
) {
    data class Address(
        @field:JacksonXmlProperty(localName = "id_customer")
        val idCustomer: String? = null,
        @field:JacksonXmlProperty(localName = "id_country")
        val idCountry: Int? = null,
        @field:JacksonXmlProperty(localName = "id_state")
        val idState: Int? = null,
        val alias: String? = null,
        val lastname: String? = null,
        val firstname: String? = null,
        val address1: String? = null,
        val city: String? = null,
        val postcode: String? = null,
        val phone: String? = null,
        val active: Int? = null
    )
}