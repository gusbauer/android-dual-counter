
package com.gusbauer.dualcounter

import android.os.Bundle
import android.graphics.Color
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import android.graphics.Typeface

class MainActivity : AppCompatActivity() {

    private var contador = 0
    private lateinit var txtNumero: TextView
    private var pulsaciones = 0
    private lateinit var txtPulsaciones: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState != null) {
            contador = savedInstanceState.getInt("contador", 0)
            pulsaciones = savedInstanceState.getInt("pulsaciones", 0)
        }

        txtNumero = findViewById(R.id.txtNumero)
        txtPulsaciones = findViewById(R.id.txtPulsaciones)

        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)
        val btnReset = findViewById<Button>(R.id.btnReset)

        btnSumar.setOnClickListener {
            contador++
            pulsaciones++
            actualizarPantalla()
            mostrarToastSiDiez()
        }

        btnRestar.setOnClickListener {
            contador--
            pulsaciones++
            actualizarPantalla()
            mostrarToastSiDiez()
        }

        btnReset.setOnClickListener {
            contador = 0
            actualizarPantalla()
        }

        actualizarPantalla()
    }


    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("contador", contador)
        outState.putInt("pulsaciones", pulsaciones)
        super.onSaveInstanceState(outState)
    }
    private fun mostrarToastSiDiez() {
        if (contador == 10) {
            Toast.makeText(
                this,
                "¡Has llegado a 10!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun actualizarPantalla() {
        txtNumero.text = "$contador"
        val digitos = contador.toString().removePrefix("-").length

        if (digitos > 2) {
            txtNumero.setTypeface(null, Typeface.BOLD)
        } else {
            txtNumero.setTypeface(null, Typeface.NORMAL)
        }

        txtPulsaciones.text = "Pulsaciones totales: $pulsaciones"

        when {
            contador > 0 -> txtNumero.setTextColor(Color.GREEN)
            contador < 0 -> txtNumero.setTextColor(Color.RED)
            else -> txtNumero.setTextColor(Color.BLACK)
        }
    }
}
