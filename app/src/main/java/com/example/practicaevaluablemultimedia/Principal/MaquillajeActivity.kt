package com.example.practicaevaluablemultimedia.Principal

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaevaluablemultimedia.Login.GestorSesion
import com.example.practicaevaluablemultimedia.Login.LoginActivity
import com.example.practicaevaluablemultimedia.R
import com.example.practicaevaluablemultimedia.databinding.ActivityMaquillajeBinding
import com.google.firebase.auth.FirebaseAuth

class MaquillajeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMaquillajeBinding
    private lateinit var gestorSesion: GestorSesion

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos el layout de la actividad mediante ViewBinding
        binding = ActivityMaquillajeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Inicializamos el gestor de sesión para limpiar preferencias al salir
        gestorSesion = GestorSesion(this)

        //Configuramos el botón de volver/salir para cerrar la sesión completa
        binding.btnVolver.setOnClickListener {
            cerrarSesion()
        }
    }

    /*Borramos la sesión guardada en SharedPreferences, cerramos sesión en
    Firebase Auth y nos redirige a LoginActivity finalizando la activity actual*/
    private fun cerrarSesion() {
        gestorSesion.cerrarSesion()
        FirebaseAuth.getInstance().signOut()

        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}