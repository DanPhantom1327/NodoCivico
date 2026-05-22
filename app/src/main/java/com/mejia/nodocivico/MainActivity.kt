package com.mejia.nodocivico

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mejia.nodocivico.adapter.ReporteAdapter
import com.mejia.nodocivico.data.local.ReportDatabase
import com.mejia.nodocivico.CrearReporteActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import android.view.View
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ReporteAdapter

    private lateinit var tvVacio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerReportes)

        recyclerView.layoutManager = LinearLayoutManager(this)

        tvVacio = findViewById(R.id.tvVacio)

        val btnNuevo = findViewById<Button>(R.id.btnNuevoReporte)

        btnNuevo.setOnClickListener {

            startActivity(
                Intent(this, CrearReporteActivity::class.java)
            )
        }

        cargarReportes()
    }

    private fun cargarReportes() {

        CoroutineScope(Dispatchers.IO).launch {

            val lista = ReportDatabase
                .getDatabase(this@MainActivity)
                .reportDao()
                .obtenerReportes()

            runOnUiThread {

                adapter = ReporteAdapter(lista)

                recyclerView.adapter = adapter

                if (lista.isEmpty()) {
                    tvVacio.visibility = View.VISIBLE
                } else {
                    tvVacio.visibility = View.GONE
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()

        cargarReportes()
    }
}