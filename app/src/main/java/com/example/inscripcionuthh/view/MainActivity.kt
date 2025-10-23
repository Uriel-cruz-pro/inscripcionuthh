package com.example.inscripcionuthh.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionuthh.R
import com.example.inscripcionuthh.contract.MainContract
import com.example.inscripcionuthh.model.Alumno
import com.example.inscripcionuthh.model.MainModel
import com.example.inscripcionuthh.presenter.MainPresenter

class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var presenter: MainPresenter
    private lateinit var etMatricula: EditText
    private lateinit var etNombre: EditText
    private lateinit var spCarrera: Spinner
    private lateinit var etPromedio: EditText
    private lateinit var btnSiguiente: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        presenter = MainPresenter(this, MainModel())

        etMatricula = findViewById(R.id.etMatricula)
        etNombre = findViewById(R.id.etNombre)
        spCarrera = findViewById(R.id.spCarrera)
        etPromedio = findViewById(R.id.etPromedio)
        btnSiguiente = findViewById(R.id.btnSiguiente)

        val carreras = arrayOf("Contaduria", "Mecatronica", "Gastronomia", "Ingenieria civil","Mecanica","Tics", "Abiotecnologia","Gestion de procesos")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        spCarrera.adapter = adapter

        btnSiguiente.setOnClickListener {
            val promedioTexto = etPromedio.text.toString().replace(",", ".")
            val promedio = promedioTexto.toDoubleOrNull()

            if (promedio == null) {
                Toast.makeText(this, "Ingresa un promedio válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val alumno = Alumno(
                etMatricula.text.toString(),
                etNombre.text.toString(),
                spCarrera.selectedItem.toString(),
                promedio
            )
            presenter.calcularPago(alumno)
        }
    }

    override fun mostrarResultado(nombre: String, descuento: Double, total: Double) {
        val intent = Intent(this, ResumenActivity::class.java)
        intent.putExtra("nombre", nombre)
        intent.putExtra("descuento", descuento * 100)
        intent.putExtra("total", total)
        startActivity(intent)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
