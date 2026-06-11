package com.mejia.nodocivico

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mejia.nodocivico.data.local.ReportDatabase
import com.mejia.nodocivico.data.local.ReporteEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CrearReporteActivity : AppCompatActivity() {

    private lateinit var etTitulo: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var etUbicacion: EditText
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crear_reporte)

        etTitulo = findViewById(R.id.etTitulo)
        etDescripcion = findViewById(R.id.etDescripcion)
        etUbicacion = findViewById(R.id.etUbicacion)
        btnGuardar = findViewById(R.id.btnGuardar)

        btnGuardar.setOnClickListener {

            val titulo = etTitulo.text.toString()
            val descripcion = etDescripcion.text.toString()
            val ubicacion = etUbicacion.text.toString()

            if (
                titulo.isEmpty() ||
                descripcion.isEmpty() ||
                ubicacion.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val reporte = ReporteEntity(
                titulo = titulo,
                descripcion = descripcion,
                ubicacion = ubicacion
            )

            CoroutineScope(Dispatchers.IO).launch {

                ReportDatabase
                    .getDatabase(this@CrearReporteActivity)
                    .reportDao()
                    .insertarReporte(reporte)

                runOnUiThread {

                    Toast.makeText(
                        this@CrearReporteActivity,
                        "Reporte guardado",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
            }
        }
    }
}