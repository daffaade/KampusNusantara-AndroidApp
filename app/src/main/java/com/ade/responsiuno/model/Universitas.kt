package com.ade.responsiuno.model

data class Universitas(
    val id: Int,
    val nama: String,
    val lokasi: String,
    val deskripsiSingkat: String,
    val deskripsiDetail: String,
    val imageUrl: String,
    val website: String,
    val akreditasi: String,
    val tahunBerdiri: Int
)
