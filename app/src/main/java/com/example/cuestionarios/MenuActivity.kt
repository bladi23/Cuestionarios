package com.example.cuestionarios
import android.app.Activity
import android.widget.Toast
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts //api clave
import android.widget.Button
import android.widget.TextView

class MenuActivity : AppCompatActivity() {
    //variables para gaurdar puntajes
    private var puntajeMates = 0
    private var puntajeIngles = 0
    private var puntajeInformatica = 0
    private var puntajeHistoria = 0
    private var puntajeMoviles = 0

    // (Guardamos el nombre para pasarlo a la pantalla final)
    private var nombreJugador = ""

    //el iniciador de la activity result api
    private val quizLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->

        // Esto es lo que se ejecuta CUANDO VUELVE de QuizActivity

        // 1. ¿Salió todo bien?
        if (result.resultCode == Activity.RESULT_OK) {

            //  Sí. Obtener los datos (el Intent de vuelta)
            val intentDeVuelta = result.data

            if (intentDeVuelta != null) {
                // Sacar los datos del Intent
                val tipoQuiz = intentDeVuelta.getStringExtra(QuizActivity.KEY_TIPO_QUIZ_DEVUELTO)
                val puntajeObtenido =
                    intentDeVuelta.getIntExtra(QuizActivity.KEY_PUNTAJE_DEVUELTO, 0)

                //  Usar un 'when' para guardar el puntaje en la variable correcta
                when (tipoQuiz) {
                    QUIZ_MATEMATICAS -> puntajeMates = puntajeObtenido
                    QUIZ_INGLES -> puntajeIngles = puntajeObtenido
                    QUIZ_INFORMATICA -> puntajeInformatica = puntajeObtenido
                    QUIZ_HISTORIA -> puntajeHistoria = puntajeObtenido
                    QUIZ_MOVILES -> puntajeMoviles = puntajeObtenido
                }

                //  un Toast de confirmación
                Toast.makeText(this, "Puntaje de $tipoQuiz: $puntajeObtenido", Toast.LENGTH_SHORT)
                    .show()
            }
        } else {
            //  usuario volvió atrás sin terminar
            Toast.makeText(this, "Quiz cancelado", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        //Recibir nombre y conectar bienvenida
        val tvBienvenida = findViewById<TextView>(R.id.tvNombreBienvenida)
        nombreJugador = intent.getStringExtra(MainActivity.NOMBRE_JUGADOR) ?: "Jugador"
        tvBienvenida.text = "Bienvenido, $nombreJugador"
        //recibir nombre y conectar vistas
        val btnMatematicas = findViewById<Button>(R.id.btnMatematicas)
        val btnIngles = findViewById<Button>(R.id.btnIngles)
        val btnInformatica = findViewById<Button>(R.id.btnInformatica)
        val btnHistoriaEc = findViewById<Button>(R.id.btnHistoriaEc)
        val btnMovil = findViewById<Button>(R.id.btnMovil)
        val btnResultadosFinales = findViewById<Button>(R.id.btnResultadosFinales)
        val btnNuevoIntento = findViewById<Button>(R.id.btnNuevoIntento)

        // logica de botones

        btnMatematicas.setOnClickListener { lanzarQuiz(QUIZ_MATEMATICAS) }
        btnInformatica.setOnClickListener { lanzarQuiz(QUIZ_INFORMATICA) }
        btnIngles.setOnClickListener { lanzarQuiz(QUIZ_INGLES) }
        btnHistoriaEc.setOnClickListener { lanzarQuiz(QUIZ_HISTORIA) }
        btnMovil.setOnClickListener { lanzarQuiz(QUIZ_MOVILES) }
        // Botón de Resultados: Lanza la pantalla final y le PASA todos los datos
        btnResultadosFinales.setOnClickListener {
            // (Crearemos esta Activity en el siguiente paso)
            val intent = Intent(this, ResultadoActivity::class.java)

            // Ponemos TODOS los datos que necesita
            intent.putExtra("NOMBRE_JUGADOR", nombreJugador)
            intent.putExtra("PUNTAJE_MATES", puntajeMates)
            intent.putExtra("PUNTAJE_INGLES", puntajeIngles)
            intent.putExtra("PUNTAJE_INFORMATICA", puntajeInformatica)
            intent.putExtra("PUNTAJE_HISTORIA", puntajeHistoria)
            intent.putExtra("PUNTAJE_MOVILES", puntajeMoviles)

            startActivity(intent)
        }

        // Botón de Nuevo Intento: Vuelve al Login
        btnNuevoIntento.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Estas "flags" limpian la pila de Activities y la reinician
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

    }// --- (D) Función de Lanzamiento ---
private fun lanzarQuiz(tipoQuiz: String){
    val intent = Intent(this, QuizActivity::class.java)
    intent.putExtra(TIPO_QUIZ, tipoQuiz)
    quizLauncher.launch(intent) // ¡Correcto!
}

// --- (E) Companion Object (Completo) ---
companion object {
    const val TIPO_QUIZ = "TIPO_QUIZ"

    // (AÑADIDO) Faltaban estos
    const val QUIZ_MATEMATICAS = "MATEMATICAS"
    const val QUIZ_INGLES = "INGLES"
    const val QUIZ_INFORMATICA = "INFORMATICA"
    const val QUIZ_HISTORIA = "HISTORIA"
    const val QUIZ_MOVILES = "MOVILES"
}
}