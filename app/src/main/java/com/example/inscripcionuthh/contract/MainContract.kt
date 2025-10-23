package com.example.inscripcionuthh.contract

import com.example.inscripcionuthh.model.Alumno

interface MainContract {

    interface View {
        fun mostrarResultado(nombre: String, descuento: Double, total: Double)
        fun mostrarError(mensaje: String)
    }

    interface Presenter {
        fun calcularPago(alumno: Alumno)
    }

    interface Model {
        fun obtenerPago(alumno: Alumno): Triple<String, Double, Double>
    }
}
