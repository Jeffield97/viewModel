package com.devsox.jetpackv1.Model

import java.util.Date

data class ResponseDTO(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: Origin,
    val location: Location,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: Date
)

data class Origin(
    val name: String,
    val url: String
)

data class Location(val name: String, val url: String)
