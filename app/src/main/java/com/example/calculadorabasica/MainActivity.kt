package com.example.calculadorabasica

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumero1 = findViewById<EditText>(R.id.etNumero1)
        val etNumero2 = findViewById<EditText>(R.id.etNumero2)
        val btnSumar = findViewById<Button>(R.id.btnSumar)

        btnSumar.setOnClickListener {

            val numero1 = etNumero1.text.toString().toIntOrNull()
            val numero2 = etNumero2.text.toString().toIntOrNull()

            val mensaje: String

            if (numero1 == null || numero2 == null) {
                mensaje = "Ingrese números válidos"
            } else {
                val resultado = numero1 + numero2
                mensaje = "Resultado: $resultado"
            }

            val toast = Toast.makeText(applicationContext, mensaje, Toast.LENGTH_LONG)

            toast.view?.let { view ->
                val params = view.layoutParams as? android.widget.FrameLayout.LayoutParams
                params?.gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
                view.layoutParams = params
            }

            toast.show()
        }
    }
}