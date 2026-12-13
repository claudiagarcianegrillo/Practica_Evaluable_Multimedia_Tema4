package com.example.practicaevaluablemultimedia.Login

import android.content.Context

/*Gestiona la persistencia local de la sesión del usuario mediante SharedPreferences*/
class GestorSesion(context: Context) {

    //Archivo de preferencias privado accesible solo por esta aplicación
    private val preferencias = context.getSharedPreferences("preferencias_sesion", Context.MODE_PRIVATE)

    //Esto guarda que el usuario ha iniciado sesión y almacena el correo
    fun guardarSesion(correo: String) {
        preferencias.edit()
            .putBoolean(CLAVE_SESION_INICIADA, true)
            .putString(CLAVE_CORREO, correo)
            //esto aplica los cambios de manera asincrona
            .apply()
    }

    /*Esto comprueba si una sesión ya activa guardada y por defecto devuelve un false*/
    fun estaLogueado(): Boolean = preferencias.getBoolean(CLAVE_SESION_INICIADA, false)

    /*Exto devuelve el correo guardado de la sesión actual o null si no existe*/
    fun obtenerCorreo(): String? = preferencias.getString(CLAVE_CORREO, null)

    //Esto elimina todos los datos de sesión almacenados en preferencias
    fun cerrarSesion() {
        preferencias.edit().clear().apply()
    }

    companion object {
        //Clave que indica si el usuario tiene ya una sesión activa guardada
        private const val CLAVE_SESION_INICIADA = "sesion_iniciada"
        //Clave donde se almacena el correo del usuario actual
        private const val CLAVE_CORREO = "correo_usuario"
    }
}