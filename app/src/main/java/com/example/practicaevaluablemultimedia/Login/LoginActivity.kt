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

/*Pantalla de acceso que gestiona el inicio de sesión, registro con verificacion
* por correo y recuperación de contraseña mediante Firebase Authentication*/
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var gestorSesion: GestorSesion

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inicializa firebase y el gestor de preferencias de sesión
        auth = FirebaseAuth.getInstance()
        gestorSesion = GestorSesion(this)

        //Si ya existe una session guardada localmente, entra directo a la pantalla principal
        if (gestorSesion.estaLogueado()) {
            irAPrincipal(gestorSesion.obtenerCorreo() ?: auth.currentUser?.email.orEmpty())
            return
        }

        //Inflamos el layout con ViewBinding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /*Acción del botón iniciar sesión valindando que el correo
        * y la contraseña no estén vacios*/
        binding.botonValidar.setOnClickListener {
            val correo = binding.editUsuario.text.toString().trim()
            val contrasena = binding.editPassword.text.toString().trim()

            if (correo.isEmpty() || contrasena.isEmpty()) {
                mostrarMensaje("Introduce correo y contraseña")
                return@setOnClickListener
            }

            iniciarSesion(correo, contrasena)
        }

        /*Acción del botón registrar a un nuevo usuario y firebase exige
        * como minimo 6 caracteres pra la contraseña*/
        binding.botonRegistro.setOnClickListener {
            val correo = binding.editUsuario.text.toString().trim()
            val contrasena = binding.editPassword.text.toString().trim()

            if (correo.isEmpty() || contrasena.length < 6) {
                mostrarMensaje("Introduce un correo válido y contraseña de al menos 6 caracteres")
                return@setOnClickListener
            }

            registrarUsuario(correo, contrasena)
        }

        /*Acción para solicitar el correo de restablecimiento de contraseña*/
        binding.textoRecuperarPassword.setOnClickListener {
            val correo = binding.editUsuario.text.toString().trim()

            if (correo.isEmpty()) {
                mostrarMensaje("Escribe primero tu correo para enviar el correo de restauración")
                return@setOnClickListener
            }

            recuperarContrasena(correo)
        }
    }

    /*Para poder iniciar sesión con el correo y la contraseña
    * necesitamos obligatoriamente que el email esté verificado*/
    private fun iniciarSesion(correo: String, contrasena: String) {
        auth.signInWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    val usuario = auth.currentUser
                    usuario?.reload()?.addOnCompleteListener {
                        val verificado = auth.currentUser?.isEmailVerified == true
                        if (verificado) {
                            gestorSesion.guardarSesion(correo)
                            irAPrincipal(correo)
                        } else {
                            auth.signOut()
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
    /*Crea una nueva cuenta en firebase y envía un correo de verificacion de cuenta*/
    private fun registrarUsuario(correo: String, contrasena: String) {
        auth.createUserWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    auth.currentUser?.sendEmailVerification()
                        ?.addOnCompleteListener { tareaVerificacion ->
                            if (tareaVerificacion.isSuccessful) {
                                mostrarMensaje("Usuario registrado, revisa tu correo para verificar la cuenta", true)
                            } else {
                                mostrarMensaje("Registrado, pero ha fallado el envío del correo de verificación")
                            }
                        }
                } else {
                    mostrarMensaje(tarea.exception?.localizedMessage ?: "Error al registrar usuario", true)
                }
            }
    }

    /*Envía un enlace de restablecimiento de contraseña al correo que se indique*/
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

    /*Nos lleva hacia MaquillajeActivity enviando el correo y cierra el LoginActivity*/
    private fun irAPrincipal(correo: String) {
        val intent = Intent(this, MaquillajeActivity::class.java).apply {
            putExtra("usuario", correo)
        }
        startActivity(intent)
        finish()
    }

    //Muestra un mensaje Toast por defecto o largo en la pantalla
    private fun mostrarMensaje(texto: String, largo: Boolean = false) {
        val duracion = if (largo) Toast.LENGTH_LONG else Toast.LENGTH_SHORT
        Toast.makeText(this, texto, duracion).show()
    }
}