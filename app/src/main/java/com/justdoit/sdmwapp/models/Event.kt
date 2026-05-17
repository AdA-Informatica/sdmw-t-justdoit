package com.justdoit.sdmwapp.models

import java.io.Serializable

data class Event(
    val id: Int,
    val name: String,
    val date: String,
    val municipality: String, // gemeente
    val address: String,
    val programInfo: String,
    val practicalInfo: String,
    val description: String
): Serializable
