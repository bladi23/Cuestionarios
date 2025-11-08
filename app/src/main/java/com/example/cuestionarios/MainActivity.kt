package com.example.cuestionarios

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    // crear constante para pasar el nombre jugador
    companion object {
        const val NOMBRE_JUGADOR = "com.example.cuestionarios.NOMBRE"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //Conectamos variables con elementos visuales
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        btnIngresar.setOnClickListener {
            //Obtenemos el nombre y lo convertimos sting
            val nombre = etNombre.text.toString()
            // Por si nombre esta vacio
            if (nombre.trim().isEmpty()) {
                etNombre.error = "¡Escribe tu nombre!"
            } else {
                //Llamamos al mensajero Intent , le decimos en que pantalla estamos y a donde vamos
                val intent = Intent(this, MenuActivity::class.java)

                // Poner el nombre en el Intent ( metemos dato en el sobre)
                intent.putExtra(NOMBRE_JUGADOR, nombre)

                // Lo llevamos al destino
                startActivity(intent)

            }
        }
    }
}