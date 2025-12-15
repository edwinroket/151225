package com.example.a151225

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtnumeroEntradas = findViewById<EditText>(R.id.edtnumeroEntradas)
        val spPelicula = findViewById<Spinner>(R.id.Pelicula)

        val peliculas = listOf("seleccione", "Acción", "Drama", "Animacion")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, peliculas)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spPelicula.adapter = adapter

        val rbgAsientos = findViewById<RadioGroup>(R.id.rbgasientos)
        val rbtNormal = findViewById<RadioButton>(R.id.rbtNormal)
        val rbtPremium = findViewById<RadioButton>(R.id.rbtPremium)

        val cbxSnack = findViewById<CheckBox>(R.id.cbxSnack)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)
        val btnContinuar = findViewById<Button>(R.id.btnGuardar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnContinuar.setOnClickListener {

            // VALIDACIONES
            val nombre = edtNombre.text.toString().trim()
            val numeroEntradasStr = edtnumeroEntradas.text.toString()

            if (nombre.length < 2) {
                Toast.makeText(this, "Ingrese un nombre válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cantidadEntradas = numeroEntradasStr.toIntOrNull()
            if (cantidadEntradas == null || cantidadEntradas <= 0) {
                Toast.makeText(this, "Ingrese una cantidad válida", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val peliculaSeleccionada = spPelicula.selectedItem.toString()
            if (peliculaSeleccionada == "seleccione") {
                Toast.makeText(this, "Seleccione una película", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val seleccionadoId = rbgAsientos.checkedRadioButtonId
            if (seleccionadoId == -1) {
                Toast.makeText(this, "Seleccione tipo de asiento", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val tipoAsiento = when (rbgAsientos.checkedRadioButtonId) {
                rbtNormal.id -> "Normal"
                rbtPremium.id -> "Premium"
                else -> "No seleccionado"
            }


            // PRECIO BASE
            val precioBase = when (peliculaSeleccionada) {
                "Acción" -> 10000
                "Drama" -> 8000
                "Animacion" -> 5000
                else -> 0
            }

            // MULTIPLICADOR
            val multiplicador = when (seleccionadoId) {
                rbtNormal.id -> 1.0
                rbtPremium.id -> 1.5
                else -> 1.0
            }

            // SNACK POR ENTRADA
            val snack = if (cbxSnack.isChecked) 2000 * cantidadEntradas else 0

            val total = ((precioBase * multiplicador).toInt() * cantidadEntradas) + snack
            txtTotal.text = "Total: $$total"


            //paso a la segunda pantalla
            val intent = Intent(this, ResumenActivity::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("cantidadEntradas", cantidadEntradas)
            intent.putExtra("peliculaSeleccionada", peliculaSeleccionada)
            intent.putExtra("tipoAsiento", tipoAsiento)
            intent.putExtra("snack", if (cbxSnack.isChecked) "Sí" else "No")
            intent.putExtra("total", total)

            startActivity(intent)
        }
    }
}
