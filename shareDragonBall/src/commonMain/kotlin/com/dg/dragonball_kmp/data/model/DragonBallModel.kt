package com.dg.dragonball_kmp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class DragonballModel(
    val items: List<Items>? = null,
    val meta: Meta? = null,
    val links: Links? = null
)

@Serializable
data class Items(
    val id: Int = 0,
    val name: String? = null,
    val ki: String? = null,
    val maxKi: String? = null,
    val race: String? = null,
    val gender: String? = null,
    val description: String? = null,
    val image: String? = null,
    val affiliation: String? = null,
    val deletedAt: String? = null
)

@Serializable
data class Meta(
    val totalItems: Int? = null,
    val itemCount: Int? = null,
    val itemsPerPage: Int? = null,
    val totalPages: Int? = null,
    val currentPage: Int? = null
)

@Serializable
data class Links(
    val first: String? = null,
    val previous: String? = null,
    val next: String? = null,
    val last: String? = null
)
