package com.mejia.nodocivico

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Conecta el XML principal de la app
        setContentView(R.layout.activity_main)
    }
}