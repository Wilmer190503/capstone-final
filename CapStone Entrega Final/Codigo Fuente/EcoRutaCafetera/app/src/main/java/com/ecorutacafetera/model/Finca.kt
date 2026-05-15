package com.ecorutacafetera.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fincas")
data class Finca(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombreFinca: String,
    val propietario: String,
    val municipio: String,
    val latitud: Double,
    val longitud: Double,
    val areaHectareas: Double,
    val estadoCultivo: String,
    val sincronizado: Boolean = false,
    val registradoPor: String = ""
)
