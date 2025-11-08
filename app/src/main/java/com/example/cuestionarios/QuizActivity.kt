package com.example.cuestionarios
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter // para el Spinner
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout // para el layout de CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {
    //definimos llaves para los datos que vamos a devolver
    companion object {
        const val KEY_TIPO_QUIZ_DEVUELTO = "TIPO_QUIZ_DEVUELTO"
        const val KEY_PUNTAJE_DEVUELTO = "PUNTAJE_DEVUELTO"
    }
    // Vistas de la UI
    // Vistas comunes
    private lateinit var tvTituloQuiz: TextView
    private lateinit var tvPregunta: TextView
    private lateinit var btnSiguiente: Button

    // Vistas por tipo de Quiz Layouts
    private lateinit var layoutCheckBoxes: LinearLayout
    private lateinit var layoutRadioButtons: RadioGroup
    private lateinit var layoutSpinner: Spinner

    // Elementos de CheckBox
    private lateinit var cbOpcion1: CheckBox
    private lateinit var cbOpcion2: CheckBox
    private lateinit var cbOpcion3: CheckBox
    private lateinit var cbOpcion4: CheckBox

    // vistas RadioButton
    private lateinit var rbOpcion1: RadioButton
    private lateinit var rbOpcion2: RadioButton
    private lateinit var rbOpcion3: RadioButton
    // estado del quiz
    private var tipoQuizActual: String? = null
    private var indicePreguntaActual = 0
    private var puntaje = 0

    // datos para todos los quiz

    // matematica checkbox
    private val preguntasMatematicas = listOf("P1. ¿Cuáles son números pares?", "P2. 1+1=?", "P3. ¿Cuáles son múltiplos de 3?")
    private val opcionesMatematicas = listOf(listOf("2", "3", "5", "6"), listOf("2", "3", "5", "6"), listOf("3", "5", "6", "8"))
    private val respuestasMatematicas = listOf(listOf(true, false, false, true), listOf(true, false, false, false), listOf(true, false, true, false))

    // informatica Spinner
    private val preguntasInformatica = listOf("P1. ¿Qué es un 'IDE'?", "P2. ¿Lenguaje para iOS?", "P3. ¿Qué significa 'HTML'?")
    private val opcionesInformatica = listOf(listOf("Elige una", "Entorno de Desarrollo Integrado", "Interfaz de Diodo", "Idea Experimental"), listOf("Elige una", "Java", "Kotlin", "Swift"), listOf("Elige una", "HyperText Markup Language", "High-Level Text", "Hyper Transfer Model"))
    private val respuestasInformatica = listOf(1, 3, 1)

    // ingles radiobutton
    private val preguntasIngles = listOf("P1. How do you say 'Gato'?", "P2. What is the plural of 'Mouse'?", "P3. 'I ___ a student.'")
    private val opcionesIngles = listOf(listOf("Dog", "Cat", "Bird"), listOf("Mouses", "Mouse", "Mice"), listOf("is", "am", "are"))
    // Guardamos el ID del RadioButton correcto
    private val respuestasIngles = listOf(R.id.rbOpcion2, R.id.rbOpcion3, R.id.rbOpcion2)

    // historia checkbox
    private val preguntasHistoria = listOf("P1. ¿Colores de la bandera de Ecuador?", "P2. ¿Capital de Ecuador?", "P3. ¿Primer Grito de Independencia?")
    private val opcionesHistoria = listOf(listOf("Amarillo", "Rojo", "Verde", "Azul"), listOf("Quito", "Guayaquil", "Cuenca", "Loja"), listOf("10-Ago-1809", "24-May-1822", "09-Oct-1820", "02-Ago-1810"))
    // (P1: Amarillo, Azul, Rojo) (P2: Quito) (P3: 10-Ago-1809 y 02-Ago-1810 se consideran)
    private val respuestasHistoria = listOf(listOf(true, true, false, true), listOf(true, false, false, false), listOf(true, false, false, false))

    // dispositivo movile RadioButton
    private val preguntasMoviles = listOf("P1. ¿Lenguaje para Android nativo?", "P2. ¿Qué es una 'Activity'?", "P3. ¿Qué es 'XML'?")
    private val opcionesMoviles = listOf(listOf("Swift", "Java", "Kotlin"), listOf("Una pantalla", "Un botón", "Una variable"), listOf("Un lenguaje de lógica", "Un lenguaje de marcado", "Una base de datos"))
    // Guardamos el ID del RadioButton correcto
    private val respuestasMoviles = listOf(R.id.rbOpcion3, R.id.rbOpcion1, R.id.rbOpcion2)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        // recibir el tipo de quiz desde menuActivity
        tipoQuizActual = intent.getStringExtra(MenuActivity.TIPO_QUIZ)

        // coenctar las vistas
        tvTituloQuiz = findViewById(R.id.tvTituloQuiz)
        tvPregunta = findViewById(R.id.tvPregunta)
        btnSiguiente = findViewById(R.id.btnSiguiente)
        // conectar Layouts
        layoutCheckBoxes = findViewById(R.id.layoutCheckBoxes)
        layoutRadioButtons = findViewById(R.id.layoutRadioButtons)
        layoutSpinner = findViewById(R.id.layoutSpinner)

        // conectar Vistas Internas
        cbOpcion1 = findViewById(R.id.cbOpcion1)
        cbOpcion2 = findViewById(R.id.cbOpcion2)
        cbOpcion3 = findViewById(R.id.cbOpcion3)
        cbOpcion4 = findViewById(R.id.cbOpcion4)

        rbOpcion1 = findViewById(R.id.rbOpcion1)
        rbOpcion2 = findViewById(R.id.rbOpcion2)
        rbOpcion3 = findViewById(R.id.rbOpcion3)

        // quiz según el tipo
        when (tipoQuizActual) {
            MenuActivity.QUIZ_MATEMATICAS -> setupQuiz(layoutCheckBoxes, "Cuestionario de Matemáticas")
            MenuActivity.QUIZ_INFORMATICA -> setupQuiz(layoutSpinner, "Cuestionario de Informática")
            MenuActivity.QUIZ_INGLES -> setupQuiz(layoutRadioButtons, "Cuestionario de Inglés")
            MenuActivity.QUIZ_HISTORIA -> setupQuiz(layoutCheckBoxes, "Cuestionario de Historia")
            MenuActivity.QUIZ_MOVILES -> setupQuiz(layoutRadioButtons, "Cuestionario de D. Móviles")
            else -> {
                Toast.makeText(this, "Error: Quiz no encontrado", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        // botón (es el mismo para todos)
        btnSiguiente.setOnClickListener {
            revisarRespuesta()
            indicePreguntaActual++
            cargarSiguientePregunta()
        }
    }

    //funciones de configuracion setup


    // REUTILIZABLE para configurar la UI
    private fun setupQuiz(layoutActivo: View, titulo: String) {
        tvTituloQuiz.text = titulo

        // Ocultar todos los layouts
        layoutCheckBoxes.visibility = View.GONE
        layoutRadioButtons.visibility = View.GONE
        layoutSpinner.visibility = View.GONE

        // Mostrar solo el layout activo
        layoutActivo.visibility = View.VISIBLE

        cargarSiguientePregunta() // Cargar la P1
    }

    // Funciones del Motor del Quiz (Cargar)

    private fun cargarSiguientePregunta() {
        // Decide qué preguntas cargar
        val terminado = when (tipoQuizActual) {
            MenuActivity.QUIZ_MATEMATICAS -> cargarPregunta(preguntasMatematicas, opcionesMatematicas, ::cargarOpcionesCheckBox)
            MenuActivity.QUIZ_INFORMATICA -> cargarPregunta(preguntasInformatica, opcionesInformatica, ::cargarOpcionesSpinner)
            MenuActivity.QUIZ_INGLES -> cargarPregunta(preguntasIngles, opcionesIngles, ::cargarOpcionesRadio)
            MenuActivity.QUIZ_HISTORIA -> cargarPregunta(preguntasHistoria, opcionesHistoria, ::cargarOpcionesCheckBox)
            MenuActivity.QUIZ_MOVILES -> cargarPregunta(preguntasMoviles, opcionesMoviles, ::cargarOpcionesRadio)
            else -> true
        }

        if (terminado) {
            terminarQuiz()
        }
    }

    // Función genérica para cargar preguntas
    private fun <T> cargarPregunta(preguntas: List<String>, opciones: List<List<T>>, cargarUI: (List<T>) -> Unit): Boolean {
        if (indicePreguntaActual < preguntas.size) {
            tvPregunta.text = preguntas[indicePreguntaActual]
            cargarUI(opciones[indicePreguntaActual])
            return false // No ha terminado
        }
        return true // Ha terminado
    }

    // Función específica para cargar UI de CheckBox
    private fun cargarOpcionesCheckBox(opciones: List<String>) {
        cbOpcion1.text = opciones[0]
        cbOpcion2.text = opciones[1]
        cbOpcion3.text = opciones[2]
        cbOpcion4.text = opciones[3]
        cbOpcion1.isChecked = false
        cbOpcion2.isChecked = false
        cbOpcion3.isChecked = false
        cbOpcion4.isChecked = false
    }

    // Función específica para cargar UI de RadioButton
    private fun cargarOpcionesRadio(opciones: List<String>) {
        rbOpcion1.text = opciones[0]
        rbOpcion2.text = opciones[1]
        rbOpcion3.text = opciones[2]
        layoutRadioButtons.clearCheck()
    }

    // Función específica para cargar UI de Spinner
    private fun cargarOpcionesSpinner(opciones: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)
        layoutSpinner.adapter = adapter
    }

    // calificacion funcion

    private fun revisarRespuesta() {
        when (tipoQuizActual) {
            MenuActivity.QUIZ_MATEMATICAS -> revisarRespuestaMatematicas()
            MenuActivity.QUIZ_INFORMATICA -> revisarRespuestaInformatica()
            MenuActivity.QUIZ_INGLES -> revisarRespuestaRadio(respuestasIngles)
            MenuActivity.QUIZ_HISTORIA -> revisarRespuestaHistoria()
            MenuActivity.QUIZ_MOVILES -> revisarRespuestaRadio(respuestasMoviles)
        }
    }

    private fun revisarRespuestaMatematicas() {
        val respuestas = respuestasMatematicas[indicePreguntaActual]
        val correcta = cbOpcion1.isChecked == respuestas[0] &&
                cbOpcion2.isChecked == respuestas[1] &&
                cbOpcion3.isChecked == respuestas[2] &&
                cbOpcion4.isChecked == respuestas[3]
        if (correcta) puntaje++
    }

    private fun revisarRespuestaHistoria() {
        val respuestas = respuestasHistoria[indicePreguntaActual]
        val correcta = cbOpcion1.isChecked == respuestas[0] &&
                cbOpcion2.isChecked == respuestas[1] &&
                cbOpcion3.isChecked == respuestas[2] &&
                cbOpcion4.isChecked == respuestas[3]
        if (correcta) puntaje++
    }

    private fun revisarRespuestaInformatica() {
        val posicionSeleccionada = layoutSpinner.selectedItemPosition
        if (posicionSeleccionada == respuestasInformatica[indicePreguntaActual]) {
            puntaje++
        }
    }

    private fun revisarRespuestaRadio(respuestas: List<Int>) {
        // ¡La lógica de RadioButton que ya conoces!
        val idSeleccionado = layoutRadioButtons.checkedRadioButtonId
        if (idSeleccionado == respuestas[indicePreguntaActual]) {
            puntaje++
        }
    }

   //fin
    private fun terminarQuiz() {
        val totalPreguntas = when (tipoQuizActual) {
            MenuActivity.QUIZ_MATEMATICAS -> preguntasMatematicas.size
            MenuActivity.QUIZ_INFORMATICA -> preguntasInformatica.size
            MenuActivity.QUIZ_INGLES -> preguntasIngles.size
            MenuActivity.QUIZ_HISTORIA -> preguntasHistoria.size
            MenuActivity.QUIZ_MOVILES -> preguntasMoviles.size
            else -> 0
        }
    //  Toast  para confirmar)
       Toast.makeText(this, "Terminaste! Puntaje: $puntaje / $totalPreguntas", Toast.LENGTH_LONG).show()

       // Crear un Intent de "vuelta"
       val intentDeVuelta = Intent()

       //  Poner los datos en el Intent de vuelta
       intentDeVuelta.putExtra(KEY_TIPO_QUIZ_DEVUELTO, tipoQuizActual)
       intentDeVuelta.putExtra(KEY_PUNTAJE_DEVUELTO, puntaje)

       //  Establecer el resultado como "OK" y adjuntar los datos
       setResult(Activity.RESULT_OK, intentDeVuelta)

       //  Cerrar esta Activity y volver
       finish()
    }
}