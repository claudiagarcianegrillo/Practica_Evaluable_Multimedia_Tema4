package com.example.practicaevaluablemultimedia.Login

import android.content.Context

class GestorSesion(context: Context) {

    private val preferencias = context.getSharedPreferences("preferencias_sesion", Context.MODE_PRIVATE)

    fun guardarSesion(correo: String) {
        preferencias.edit()
            .putBoolean(CLAVE_SESION_INICIADA, true)
            .putString(CLAVE_CORREO, correo)
            .apply()
    }

    fun estaLogueado(): Boolean = preferencias.getBoolean(CLAVE_SESION_INICIADA, false)

    fun obtenerCorreo(): String? = preferencias.getString(CLAVE_CORREO, null)

    fun cerrarSesion() {
        preferencias.edit().clear().apply()
    }

    companion object {
        private const val CLAVE_SESION_INICIADA = "sesion_iniciada"
        private const val CLAVE_CORREO = "correo_usuario"
    }
}