package com.mejia.nodocivico.model

data class PostResponse(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)