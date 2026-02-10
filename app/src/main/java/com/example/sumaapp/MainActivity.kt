package com.example.sumaapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias
        val n1 = findViewById<EditText>(R.id.etNumero1)
        val n2 = findViewById<EditText>(R.id.etNumero2)
        val btn = findViewById<Button>(R.id.btnCalcular)
        val resultado = findViewById<TextView>(R.id.tvResultado)

        btn.setOnClickListener {
            val num1Str = n1.text.toString()
            val num2Str = n2.text.toString()

            if (num1Str.isNotEmpty() && num2Str.isNotEmpty()) {
                // Convertir a Double para permitir decimales
                val suma = num1Str.toDouble() + num2Str.toDouble()
                resultado.text = "Resultado: $suma"
            } else {
                Toast.makeText(this, "Por favor llena ambos campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}