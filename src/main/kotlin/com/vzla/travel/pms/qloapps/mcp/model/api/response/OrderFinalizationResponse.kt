package com.vzla.travel.pms.qloapps.mcp.model.api.response

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class OrderFinalizationResponse(
    val order: Order? = null
) {
    data class Order(
        val id: String? = null,
        @field:JsonProperty("id_address_delivery")
        val idAddressDelivery: String? = null,
        @field:JsonProperty("id_address_invoice")
        val idAddressInvoice: String? = null,
        @field:JsonProperty("id_cart")
        val idCart: String? = null,
        @field:JsonProperty("id_currency")
        val idCurrency: String? = null,
        @field:JsonProperty("id_lang")
        val idLang: String? = null,
        @field:JsonProperty("id_customer")
        val idCustomer: String? = null,
        @field:JsonProperty("id_carrier")
        val idCarrier: String? = null,
        @field:JsonProperty("id_shop_group")
        val idShopGroup: String? = null,
        @field:JsonProperty("id_shop")
        val idShop: String? = null,
        @field:JsonProperty("current_state")
        val currentState: String? = null,
        @field:JsonProperty("secure_key")
        val secureKey: String? = null,
        val payment: String? = null,
        val module: String? = null,
        val recyclable: String? = null,
        val gift: String? = null,
        @field:JsonProperty("gift_message")
        val giftMessage: String? = null,
        @field:JsonProperty("mobile_theme")
        val mobileTheme: String? = null,
        @field:JsonProperty("delivery_option")
        val deliveryOption: String? = null,
        @field:JsonProperty("total_discounts")
        val totalDiscounts: String? = null,
        @field:JsonProperty("total_discounts_tax_incl")
        val totalDiscountsTaxIncl: String? = null,
        @field:JsonProperty("total_discounts_tax_excl")
        val totalDiscountsTaxExcl: String? = null,
        @field:JsonProperty("total_paid")
        val totalPaid: String? = null,
        @field:JsonProperty("total_paid_tax_incl")
        val totalPaidTaxIncl: String? = null,
        @field:JsonProperty("total_paid_tax_excl")
        val totalPaidTaxExcl: String? = null,
        @field:JsonProperty("total_paid_real")
        val totalPaidReal: String? = null,
        @field:JsonProperty("total_products")
        val totalProducts: String? = null,
        @field:JsonProperty("total_products_wt")
        val totalProductsWt: String? = null,
        @field:JsonProperty("total_shipping")
        val totalShipping: String? = null,
        @field:JsonProperty("total_shipping_tax_incl")
        val totalShippingTaxIncl: String? = null,
        @field:JsonProperty("total_shipping_tax_excl")
        val totalShippingTaxExcl: String? = null,
        @field:JsonProperty("total_wrapping")
        val totalWrapping: String? = null,
        @field:JsonProperty("total_wrapping_tax_incl")
        val totalWrappingTaxIncl: String? = null,
        @field:JsonProperty("total_wrapping_tax_excl")
        val totalWrappingTaxExcl: String? = null,
        val invoice_number: String? = null,
        val invoice_date: LocalDateTime? = null,
        @field:JsonProperty("delivery_number")
        val deliveryNumber: String? = null,
        @field:JsonProperty("delivery_date")
        val deliveryDate: LocalDateTime? = null,
        val valid: String? = null,
        @field:JsonProperty("date_add")
        val dateAdd: LocalDateTime? = null,
        @field:JsonProperty("date_upd")
        val dateUpd: LocalDateTime? = null,
        @field:JsonProperty("shipping_number")
        val shippingNumber: String? = null,
        val reference: String? = null,
        @field:JsonProperty("total_shipping_price_tax_incl")
        val totalShippingPriceTaxIncl: String? = null,
        @field:JsonProperty("total_shipping_price_tax_excl")
        val totalShippingPriceTaxExcl: String? = null,
        @field:JsonProperty("round_mode")
        val roundMode: String? = null,
        @field:JsonProperty("round_type")
        val roundType: String? = null,
        @field:JsonProperty("conversion_rate")
        val conversionRate: String? = null,
        @field:JsonProperty("transaction_id")
        val transactionId: String? = null,
        @field:JsonProperty("payment_type")
        val paymentType: String? = null
    )
}