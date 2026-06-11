package com.mejia.nodocivico

import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mejia.nodocivico.adapter.ReporteAdapter
import com.mejia.nodocivico.data.local.ReportDatabase
import com.mejia.nodocivico.data.local.ReporteEntity
import com.mejia.nodocivico.network.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ReporteAdapter
    private lateinit var tvVacio: TextView
    private lateinit var tvConexion: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerReportes)
        recyclerView.layoutManager = LinearLayoutManager(this)

        tvVacio = findViewById(R.id.tvVacio)
        tvConexion = findViewById(R.id.tvConexion)

        val btnNuevo = findViewById<Button>(R.id.btnNuevoReporte)
        val btnSincronizar = findViewById<Button>(R.id.btnSincronizar)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        actualizarEstadoConexion()

        btnNuevo.setOnClickListener {
            startActivity(
                Intent(this, CrearReporteActivity::class.java)
            )
        }

        btnSincronizar.setOnClickListener {
            sincronizarApi()
        }

        // 🔥 CERRAR SESIÓN
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        cargarReportes()
        probarApi()
    }

    override fun onResume() {
        super.onResume()
        cargarReportes()
        actualizarEstadoConexion()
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

                tvVacio.visibility =
                    if (lista.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    private fun probarApi() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val posts = RetrofitClient.api.getPosts()

                Log.d("API_TEST", "Posts recibidos: ${posts.size}")

                if (posts.isNotEmpty()) {
                    Log.d("API_TEST", posts[0].title)
                }

            } catch (e: Exception) {
                Log.e("API_TEST", "Error: ${e.message}")
            }
        }
    }

    private fun sincronizarApi() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val posts = RetrofitClient.api.getPosts()

                val reportesApi = posts.take(5).map {
                    ReporteEntity(
                        titulo = "[API] ${it.title}",
                        descripcion = it.body,
                        ubicacion = "Servidor",
                        estado = "Sincronizado"
                    )
                }

                val dao = ReportDatabase
                    .getDatabase(this@MainActivity)
                    .reportDao()

                dao.eliminarReportesApi()
                dao.insertarTodos(reportesApi)

                runOnUiThread {
                    Toast.makeText(
                        this@MainActivity,
                        "API sincronizada correctamente",
                        Toast.LENGTH_SHORT
                    ).show()

                    cargarReportes()
                }

            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(
                        this@MainActivity,
                        "Error al sincronizar",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun actualizarEstadoConexion() {
        val connectivityManager =
            getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager

        val network = connectivityManager.activeNetwork

        if (network == null) {
            tvConexion.text = "🔴 Sin Internet"
            return
        }

        val capabilities =
            connectivityManager.getNetworkCapabilities(network)

        tvConexion.text =
            if (capabilities != null &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            ) {
                "🟢 Conectado"
            } else {
                "🔴 Sin Internet"
            }
    }
}