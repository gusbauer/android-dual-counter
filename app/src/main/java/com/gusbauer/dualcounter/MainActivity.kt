
package com.gusbauer.dualcounter

import android.os.Bundle
import android.graphics.Color
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var contador = 0
    private lateinit var txtNumero: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtNumero = findViewById(R.id.txtNumero)

        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)

        btnSumar.setOnClickListener {
            contador++
            actualizarPantalla()
        }

        btnRestar.setOnClickListener {
            contador--
            actualizarPantalla()
        }

        actualizarPantalla()
    }

    private fun actualizarPantalla() {
        txtNumero.text = "$contador"

        when {
            contador > 0 -> txtNumero.setTextColor(Color.GREEN)
            contador < 0 -> txtNumero.setTextColor(Color.RED)
            else -> txtNumero.setTextColor(Color.BLACK)
        }
    }
}
