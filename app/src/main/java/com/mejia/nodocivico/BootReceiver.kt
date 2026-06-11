package com.mejia.nodocivico

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context?,
        intent: Intent?
    ) {

        if (
            intent?.action ==
            Intent.ACTION_BOOT_COMPLETED
        ) {

            Toast.makeText(
                context,
                "Nodo Cívico listo después del reinicio",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}