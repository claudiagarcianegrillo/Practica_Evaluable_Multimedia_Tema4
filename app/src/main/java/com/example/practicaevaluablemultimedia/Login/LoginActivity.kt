package com.example.practicaevaluablemultimedia.Login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaevaluablemultimedia.Principal.MaquillajeActivity
import com.example.practicaevaluablemultimedia.R
import com.example.practicaevaluablemultimedia.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var gestorSesion: GestorSesion

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        gestorSesion = GestorSesion(this)

        if (gestorSesion.estaLogueado() && auth.currentUser != null) {
            irAPrincipal(gestorSesion.obtenerCorreo() ?: auth.currentUser?.email.orEmpty())
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.botonValidar.setOnClickListener {
            val correo = binding.editUsuario.text.toString().trim()
            val contrasena = binding.editPassword.text.toString().trim()

            if (correo.isEmpty() || contrasena.isEmpty()) {
                mostrarMensaje("Introduce correo y contraseña")
                return@setOnClickListener
            }

            iniciarSesion(correo, contrasena)
        }

        binding.botonRegistro.setOnClickListener {
            val correo = binding.editUsuario.text.toString().trim()
            val contrasena = binding.editPassword.text.toString().trim()

            if (correo.isEmpty() || contrasena.length < 6) {
                mostrarMensaje("Introduce un correo válido y contraseña de al menos 6 caracteres")
                return@setOnClickListener
            }

            registrarUsuario(correo, contrasena)
        }

        binding.textoRecuperarPassword.setOnClickListener {
            val correo = binding.editUsuario.text.toString().trim()

            if (correo.isEmpty()) {
                mostrarMensaje("Escribe primero tu correo para enviar la restauración")
                return@setOnClickListener
            }

            recuperarContrasena(correo)
        }
    }

    private fun iniciarSesion(correo: String, contrasena: String) {
        auth.signInWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    val usuario = auth.currentUser
                    usuario?.reload()?.addOnCompleteListener {
                        if (usuario.isEmailVerified) {
                            gestorSesion.guardarSesion(correo)
                            irAPrincipal(correo)
                        } else {
                            mostrarMensaje("Confirma primero tu correo electrónico antes de iniciar sesión", true)
                        }
                    }
                } else {
                    val error = when (tarea.exception) {
                        is FirebaseAuthInvalidUserException -> "El usuario no existe"
                        is FirebaseAuthInvalidCredentialsException -> getString(R.string.mensaje_error)
                        else -> tarea.exception?.localizedMessage ?: getString(R.string.mensaje_error)
                    }
                    mostrarMensaje(error)
                }
            }
    }

    private fun registrarUsuario(correo: String, contrasena: String) {
        auth.createUserWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    auth.currentUser?.sendEmailVerification()
                        ?.addOnCompleteListener { tareaVerificacion ->
                            if (tareaVerificacion.isSuccessful) {
                                mostrarMensaje("Usuario registrado. Revisa tu correo para verificar la cuenta.", true)
                            } else {
                                mostrarMensaje("Registrado, pero falló el envío del correo de verificación")
                            }
                        }
                } else {
                    mostrarMensaje(tarea.exception?.localizedMessage ?: "Error al registrar usuario", true)
                }
            }
    }

    private fun recuperarContrasena(correo: String) {
        auth.sendPasswordResetEmail(correo)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    mostrarMensaje("Correo de restauración enviado a $correo", true)
                } else {
                    mostrarMensaje(tarea.exception?.localizedMessage ?: "No se pudo enviar el correo", true)
                }
            }
    }

    private fun irAPrincipal(correo: String) {
        val intent = Intent(this, MaquillajeActivity::class.java).apply {
            putExtra("usuario", correo)
        }
        startActivity(intent)
        finish()
    }

    private fun mostrarMensaje(texto: String, largo: Boolean = false) {
        val duracion = if (largo) Toast.LENGTH_LONG else Toast.LENGTH_SHORT
        Toast.makeText(this, texto, duracion).show()
    }
}