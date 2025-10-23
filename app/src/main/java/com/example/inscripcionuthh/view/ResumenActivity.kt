package com.example.inscripcionuthh.view

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionuthh.R

class ResumenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumen)

        val tvNombre = findViewById<TextView>(R.id.tvNombre)
        val tvDescuento = findViewById<TextView>(R.id.tvDescuento)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        val nombre = intent.getStringExtra("nombre")
        val descuento = intent.getDoubleExtra("descuento", 0.0)
        val total = intent.getDoubleExtra("total", 0.0)

        tvNombre.text = "Nombre: $nombre"
        tvDescuento.text = "Descuento: ${"%.0f".format(descuento)}%"
        tvTotal.text = "Total a pagar: $${"%.2f".format(total)}"
    }
}
