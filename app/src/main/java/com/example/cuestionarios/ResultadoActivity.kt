package com.example.cuestionarios

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        // conectar todas las Vistas
        val tvNombreFinal = findViewById<TextView>(R.id.tvNombreFinal)
        val tvResultadoMates = findViewById<TextView>(R.id.tvResultadoMates)
        val tvResultadoIngles = findViewById<TextView>(R.id.tvResultadoIngles)
        val tvResultadoInformatica = findViewById<TextView>(R.id.tvResultadoInformatica)
        val tvResultadoHistoria = findViewById<TextView>(R.id.tvResultadoHistoria)
        val tvResultadoMoviles = findViewById<TextView>(R.id.tvResultadoMoviles)
        val tvCalificacionFinal = findViewById<TextView>(R.id.tvCalificacionFinal)
        val btnVolverMenu = findViewById<Button>(R.id.btnVolverMenu)

        // recibir TODOS los datos del Intent
        // Usamos las llaves que definimos en MenuActivity
        val nombre = intent.getStringExtra("NOMBRE_JUGADOR") ?: "Jugador"
        val puntajeMates = intent.getIntExtra("PUNTAJE_MATES", 0)
        val puntajeIngles = intent.getIntExtra("PUNTAJE_INGLES", 0)
        val puntajeInformatica = intent.getIntExtra("PUNTAJE_INFORMATICA", 0)
        val puntajeHistoria = intent.getIntExtra("PUNTAJE_HISTORIA", 0)
        val puntajeMoviles = intent.getIntExtra("PUNTAJE_MOVILES", 0)

        // Calcular el Promedio Final ---
        // Asumimos 3 preguntas por quiz total 15 preguntas
        val puntajeTotal = puntajeMates + puntajeIngles + puntajeInformatica + puntajeHistoria + puntajeMoviles

        // Calculamos el promedio sobre 10 (puntajeTotal / 15) * 10)
        // Usamos .toDouble() para asegurar un cálculo decimal
        val promedioSobre10 = (puntajeTotal.toDouble() / 15.0) * 10.0

        // Mostrar los datos en los TextViews ---
        tvNombreFinal.text = "Nombre: $nombre"

        // Ponemos X/3, asumiendo que todos tienen 3 preguntas
        tvResultadoMates.text = "Matemáticas: $puntajeMates/3"
        tvResultadoIngles.text = "Ingles: $puntajeIngles/3"
        tvResultadoInformatica.text = "Informática: $puntajeInformatica/3"
        tvResultadoHistoria.text = "Historia del Ecuador: $puntajeHistoria/3"
        tvResultadoMoviles.text = "Dispositivos Móviles: $puntajeMoviles/3"

        // Formateamos el promedio a un solo decimal (ej: 6.7)
        tvCalificacionFinal.text = "Calificación Final: ${String.format("%.1f", promedioSobre10)}/10"

        // Lógica del Botón Menu
        btnVolverMenu.setOnClickListener {
            // Cierra esta pantalla y vuelve a MenuActivity que ya estaba abierta
            finish()
        }
    }
}