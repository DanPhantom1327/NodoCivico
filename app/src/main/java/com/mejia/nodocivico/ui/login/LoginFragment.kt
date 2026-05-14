package com.mejia.nodocivico.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.mejia.nodocivico.R

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Infla el XML del fragment
        val view = inflater.inflate(
            R.layout.fragment_login,
            container,
            false
        )

        // Referencia al botón
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        // Evento click
        btnLogin.setOnClickListener {

            // Navega hacia HomeFragment
            findNavController().navigate(
                R.id.action_loginFragment_to_homeFragment
            )
        }

        return view
    }
}