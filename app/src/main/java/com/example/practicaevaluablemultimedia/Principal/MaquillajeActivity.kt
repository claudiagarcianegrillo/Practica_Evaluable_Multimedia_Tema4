package com.example.practicaevaluablemultimedia.Principal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaevaluablemultimedia.Login.GestorSesion
import com.example.practicaevaluablemultimedia.Login.LoginActivity
import com.example.practicaevaluablemultimedia.databinding.ActivityMaquillajeBinding
import com.google.firebase.auth.FirebaseAuth

class MaquillajeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMaquillajeBinding
    private lateinit var gestorSesion: GestorSesion

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMaquillajeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        gestorSesion = GestorSesion(this)

        binding.btnVolver.setOnClickListener {
            gestorSesion.cerrarSesion()
            FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        }
    }
}