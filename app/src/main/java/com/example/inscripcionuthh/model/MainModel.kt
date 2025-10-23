package com.example.inscripcionuthh.model

import com.example.inscripcionuthh.contract.MainContract

class MainModel : MainContract.Model {

    private val precioBase = 1500.0

    override fun obtenerPago(alumno: Alumno): Triple<String, Double, Double> {
        val descuento = when {
            alumno.promedio >= 9.5 -> 0.40
            alumno.promedio >= 8.3 -> 0.20
            else -> 0.0
        }

        val total = precioBase - (precioBase * descuento)
        return Triple("${(descuento * 100)}%", descuento, total)
    }
}
