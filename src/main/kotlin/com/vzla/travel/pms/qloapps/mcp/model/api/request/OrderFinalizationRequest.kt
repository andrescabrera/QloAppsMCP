package com.vzla.travel.pms.qloapps.mcp.model.api.request

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement
import com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation

@NoArgAnnotation
@JacksonXmlRootElement(localName = "qloapps")
data class OrderFinalizationRequest(
    @field:JacksonXmlProperty(localName = "order")
    val order: Order? = null
) {
    data class Order(
        @field:JacksonXmlProperty(localName = "id_cart")
        val idCart: String? = null,
        @field:JacksonXmlProperty(localName = "id_customer")
        val idCustomer: String? = null,
        @field:JacksonXmlProperty(localName = "id_address_delivery")
        val idAddressDelivery: String? = null,
        @field:JacksonXmlProperty(localName = "id_address_invoice")
        val idAddressInvoice: String? = null,
        @field:JacksonXmlProperty(localName = "id_lang")
        val idLang: String? = null,
        @field:JacksonXmlProperty(localName = "id_carrier")
        val idCarrier: Int? = null,
        @field:JacksonXmlProperty(localName = "id_shop_group")
        val idShopGroup: Int? = null,
        @field:JacksonXmlProperty(localName = "id_shop")
        val idShop: Int? = null,
        @field:JacksonXmlProperty(localName = "current_state")
        val currentState: Int? = null,
        val payment: String? = null,
        val module: String? = null,
        @field:JacksonXmlProperty(localName = "secure_key")
        val secureKey: String? = null,
        @field:JacksonXmlProperty(localName = "total_paid")
        val totalPaid: Double? = null,
        @field:JacksonXmlProperty(localName = "total_paid_real")
        val totalPaidReal: Double? = null,
        @field:JacksonXmlProperty(localName = "total_products")
        val totalProducts: Double? = null,
        @field:JacksonXmlProperty(localName = "total_products_wt")
        val totalProductsWt: Double? = null,
        @field:JacksonXmlProperty(localName = "round_mode")
        val roundMode: Int? = null,
        @field:JacksonXmlProperty(localName = "round_type")
        val roundType: Int? = null,
        @field:JacksonXmlProperty(localName = "conversion_rate")
        val conversionRate: String? = null,
        val reference: String? = null,
        @field:JacksonXmlProperty(localName = "id_currency")
        val idCurrency: Int? = null,
        // id_lang repeated in postman, handled above
        @field:JacksonXmlProperty(localName = "invoice_number")
        val invoiceNumber: Int? = null,
        @field:JacksonXmlProperty(localName = "invoice_date")
        val invoiceDate: String? = null, // YYYY-MM-DD
        val valid: Int? = null,
        @field:JacksonXmlProperty(localName = "date_add")
        val dateAdd: String? = null, // YYYY-MM-DD
        @field:JacksonXmlProperty(localName = "date_upd")
        val dateUpd: String? = null, // YYYY-MM-DD
        @field:JacksonXmlProperty(localName = "transaction_id")
        val transactionId: String? = null,
        @field:JacksonXmlProperty(localName = "payment_type")
        val paymentType: Int? = null,
        @field:JacksonXmlProperty(localName = "associations")
        val associations: Associations? = null
    )

    data class Associations(
        @field:JacksonXmlProperty(localName = "bookings")
        @field:JacksonXmlElementWrapper(useWrapping = false)
        val bookings: List<Booking>? = null
    )

    data class Booking(
        val id: String? = null // This is the ID of the cart_booking entry
    )
}