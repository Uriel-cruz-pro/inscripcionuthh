package com.example.inscripcionuthh.presenter

import com.example.inscripcionuthh.contract.MainContract
import com.example.inscripcionuthh.model.Alumno

class MainPresenter(
    private val view: MainContract.View,
    private val model: MainContract.Model
) : MainContract.Presenter {

    override fun calcularPago(alumno: Alumno) {
        if (alumno.nombre.isEmpty() || alumno.matricula.isEmpty()) {
            view.mostrarError("Por favor, llena todos los campos.")
        } else {
            val (textoDescuento, descuento, total) = model.obtenerPago(alumno)
            view.mostrarResultado(alumno.nombre, descuento, total)
        }
    }
}
