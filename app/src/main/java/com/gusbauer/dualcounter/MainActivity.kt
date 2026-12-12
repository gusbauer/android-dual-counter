
package com.gusbauer.dualcounter

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtNumero = findViewById<TextView>(R.id.txtNumero)
        val btnSumar = findViewById<Button>(R.id.btnSumar)

        btnSumar.setOnClickListener {
            contador++
            txtNumero.text = "$contador"


            val btnRestar = findViewById<Button>(R.id.btnRestar)

            btnRestar.setOnClickListener {
                contador--
                txtNumero.text = "$contador"
            }

        }
    }
}
