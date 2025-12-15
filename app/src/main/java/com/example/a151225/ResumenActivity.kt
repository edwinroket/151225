package com.example.a151225

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResumenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resumen)

        // Enlazar el TextView donde se mostrara el resumen
        val txtResumen = findViewById<TextView>(R.id.txtResumen)

        // Recibir los datos pasados con el Intent
        val nombre = intent.getStringExtra("nombre")
        val cantidadEntradas = intent.getIntExtra("cantidadEntradas", 0)
        val peliculaSeleccionada = intent.getStringExtra("peliculaSeleccionada")
        val tipoAsiento = intent.getStringExtra("tipoAsiento") ?: "No informado"
        val snack = intent.getIntExtra("snack", 0)
        val total = intent.getIntExtra("total", 0)

        // Mostrar los datos recibidos en el TextView
        txtResumen.text = """
            Nombre: $nombre
            Cantidad de entradas: $cantidadEntradas
            Película: $peliculaSeleccionada
            Tipo de asiento: $tipoAsiento
            Snack: $snack
            Total: $$total
        """.trimIndent()


        // Asegurar que la UI se ajuste al tamanio de la pantalla
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
