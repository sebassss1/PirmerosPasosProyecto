package com.example.proyectoprimerospasos

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val nombres = listOf("Sebastian", "Victor", "Mauricio", "George", "Jordi", "Unai")
    private val nombresDisponibles = mutableListOf<String>()
    private val nombresUsados = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nombresDisponiblesTextView: TextView = findViewById(R.id.nameTextView)
        val nombresUsadosTextView: TextView = findViewById(R.id.usedNamesTextView)
        val botonRandom: Button = findViewById(R.id.botonRandom)

        fun updateTextViews() {
            nombresDisponiblesTextView.text = nombresDisponibles.joinToString(", ")
            nombresUsadosTextView.text = "Alumnos elegidos: ${nombresUsados.joinToString(", ")}"

            if (nombresDisponibles.isEmpty()) {
                botonRandom.text = "Reiniciar"
                nombresDisponiblesTextView.text = "¡Sin alumnos!"
            } else {
                botonRandom.text = "Gira la ruleta"
            }
        }

        // Initial setup
        nombresDisponibles.addAll(nombres)
        updateTextViews()

        botonRandom.setOnClickListener {
            if (nombresDisponibles.isEmpty()) {
                // Reset
                nombresDisponibles.addAll(nombres)
                nombresUsados.clear()
            } else {
                // Move a name
                val randomIndex = nombresDisponibles.indices.random()
                val randomName = nombresDisponibles.removeAt(randomIndex)
                nombresUsados.add(randomName)
            }
            updateTextViews()
        }
    }
}