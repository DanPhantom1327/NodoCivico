package com.mejia.nodocivico.ui.splash

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.mejia.nodocivico.R

class SplashFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Infla el XML del fragment
        val view = inflater.inflate(
            R.layout.fragment_splash,
            container,
            false
        )

        // Espera 2 segundos antes de navegar
        Handler(Looper.getMainLooper()).postDelayed({

            // Navega hacia LoginFragment
            findNavController().navigate(
                R.id.action_splashFragment_to_loginFragment
            )

        }, 2000)

        return view
    }
}