package com.example.data.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DolarResponse(
    @Json(name = "compra") val compra: Double,
    @Json(name = "venta") val venta: Double,
    @Json(name = "nombre") val nombre: String?,
    @Json(name = "fuente") val fuente: String?,
    @Json(name = "fechaActualizacion") val fechaActualizacion: String?
)
