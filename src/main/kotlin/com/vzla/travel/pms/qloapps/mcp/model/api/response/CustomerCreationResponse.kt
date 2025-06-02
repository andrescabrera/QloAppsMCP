package com.vzla.travel.pms.qloapps.mcp.model.api.response

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class CustomerCreationResponse(
    val customer: Customer? = null
) {
    data class Customer(
        val id: String? = null,
        @field:JsonProperty("id_default_group")
        val idDefaultGroup: Int? = null,
        @field:JsonProperty("id_lang")
        val idLang: Int? = null,
        @field:JsonProperty("newsletter_date_add")
        val newsletterDateAdd: LocalDateTime? = null,
        @field:JsonProperty("ip_registration_newsletter")
        val ipRegistrationNewsletter: String? = null,
        @field:JsonProperty("last_passwd_gen")
        val lastPasswdGen: LocalDateTime? = null,
        @field:JsonProperty("secure_key")
        val secureKey: String? = null,
        val deleted: String? = null,
        val passwd: String? = null,
        val phone: String? = null,
        val lastname: String? = null,
        val firstname: String? = null,
        val email: String? = null,
        @field:JsonProperty("id_gender")
        val idGender: String? = null,
        val birthday: String? = null,
        val newsletter: String? = null,
        val optin: String? = null,
        val website: String? = null,
        val company: String? = null,
        val siret: String? = null,
        val ape: String? = null,
        @field:JsonProperty("outstanding_allow_amount")
        val outstandingAllowAmount: String? = null,
        @field:JsonProperty("show_public_prices")
        val showPublicPrices: String? = null,
        @field:JsonProperty("id_risk")
        val idRisk: String? = null,
        @field:JsonProperty("max_payment_days")
        val maxPaymentDays: String? = null,
        val active: String? = null,
        val note: String? = null,
        @field:JsonProperty("is_guest")
        val isGuest: String? = null,
        @field:JsonProperty("id_shop")
        val idShop: String? = null,
        @field:JsonProperty("id_shop_group")
        val idShopGroup: String? = null,
        @field:JsonProperty("date_add")
        val dateAdd: LocalDateTime? = null,
        @field:JsonProperty("date_upd")
        val dateUpd: LocalDateTime? = null,
        val associations: Associations? = null
    )

    data class Associations(
        val groups: List<Group>? = null
    )

    data class Group(
        val id: String? = null
    )
}