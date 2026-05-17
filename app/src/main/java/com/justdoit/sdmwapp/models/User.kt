package com.justdoit.sdmwapp.models

import java.io.Serializable

data class User(
    val id: Int,
    val login: String,
    val password: String,
    val permissions: String? = null, // kan leeg zijn
    val groupId: Int? = null // kan leeg zijn
): Serializable
