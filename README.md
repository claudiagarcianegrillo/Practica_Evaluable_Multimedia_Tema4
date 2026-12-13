# LumiSkin — App de Maquillaje (Android)

Aplicacion Android desarrollada en Kotlin con ViewBinding, Firebase Authentication y SharedPreferences para la gestion de usuarios, persistencia de sesion y administracion de un catalogo de productos de maquillaje mediante RecyclerView, fragmentos y dialogos modales.

---

## Autoria y contexto academico

* Autora: Claudia Garcia Negrillo
* Curso: 2.º DAM (Desarrollo de Aplicaciones Multiplataforma)
* Proyecto / Aplicacion: LumiSkin — App de maquillaje (practicaevaluablemultimedia)

---

## Caracteristicas principales

* Autenticacion con Firebase (LoginActivity):
  * Inicio de sesion con correo y contrasena exigiendo verificacion previa del correo electronico (isEmailVerified).
  * Registro de nuevos usuarios con envio automatico de correo de verificacion (sendEmailVerification()).
  * Recuperacion de contrasena mediante correo de restablecimiento (sendPasswordResetEmail()).
* Persistencia local de sesion (GestorSesion):
  * Almacena en SharedPreferences (preferencias_sesion, MODE_PRIVATE) si hay una sesion activa (sesion_iniciada) y el correo del usuario (correo_usuario).
  * Permite entrar directamente a MaquillajeActivity al reabrir la aplicacion si la sesion esta activa, y limpia los datos con clear().apply() al cerrar sesion.
* Catalogo y gestion en memoria (RepositorioMaquillaje + Maquillaje):
  * Repositorio singleton (object) que centraliza las categorias (Labios, Ojos, Rostro, Unas, Cejas, Pestanas) y la lista mutable de productos.
  * Operaciones de consulta, alta, edicion y eliminacion compartidas entre los componentes de la pantalla principal.
* Listas, fragmentos y dialogos:
  * FragmentoHorizontal y AdaptadorTipos para mostrar las categorias en un RecyclerView horizontal.
  * FragmentoVertical y AdaptadorMaquillaje para mostrar los productos en un RecyclerView vertical con acciones de editar y eliminar.
  * DialogoMaquillaje (alta y edicion con Spinner y validacion de campos) y DialogoEliminar (confirmacion de borrado).
* Flujo tradicional con Intent:
  * Navegacion entre actividades mediante Intent y finish(), sin dependencia de Navigation Component ni Safe Args.

---

## Estructura del proyecto

app/
├── manifests/
├── kotlin+java/
│   └── com.example.practicaevaluablemultimedia/
│       ├── Login/
│       │   ├── GestorSesion.kt
│       │   └── LoginActivity.kt
│       └── Principal/
│           ├── Adaptadores/
│           │   ├── AdaptadorMaquillaje.kt
│           │   └── AdaptadorTipos.kt
│           ├── Datos/
│           │   └── RepositorioMaquillaje.kt
│           ├── Dialogos/
│           │   ├── DialogoEliminar.kt
│           │   └── DialogoMaquillaje.kt
│           ├── Fragmentos/
│           │   ├── FragmentoHorizontal.kt
│           │   └── FragmentoVertical.kt
│           ├── Modelo/
│           │   └── Maquillaje.kt
│           └── MaquillajeActivity.kt
└── res/
    ├── drawable/
    ├── layout/
    │   ├── activity_login.xml
    │   ├── activity_maquillaje.xml
    │   ├── dialog_maquillaje.xml
    │   ├── fragmento_horizontal.xml
    │   ├── fragmento_vertical.xml
    │   ├── item_maquillaje.xml
    │   └── item_tipo.xml
    ├── mipmap/
    ├── values/
    └── xml/

---

## Descripcion de componentes

* GestorSesion (Login): Encapsula SharedPreferences (guardarSesion, estaLogueado, obtenerCorreo, cerrarSesion).
* LoginActivity (Login): Gestiona el acceso automatico si hay sesion guardada, login con correo verificado, registro y recuperacion de contrasena en Firebase Auth.
* MaquillajeActivity (Principal): Actividad principal tras el login; configura ViewBinding, gestiona btnVolver y ejecuta el cierre de sesion (GestorSesion.cerrarSesion() + FirebaseAuth.signOut() + vuelta a LoginActivity).
* Maquillaje (Principal.Modelo): data class con nombre, tipo y foto (Int de recurso drawable).
* RepositorioMaquillaje (Principal.Datos): Singleton (object) en memoria con categorias, productos iniciales y metodos para obtener, agregar, editar y eliminar elementos.
* AdaptadorTipos (Principal.Adaptadores): Adaptador de RecyclerView con ItemTipoBinding para mostrar las categorias de maquillaje.
* AdaptadorMaquillaje (Principal.Adaptadores): Adaptador de RecyclerView con ItemMaquillajeBinding para pintar cada producto y notificar alEditar y alEliminar.
* FragmentoHorizontal (Principal.Fragmentos): Muestra las categorias en un RecyclerView con LinearLayoutManager.HORIZONTAL usando RepositorioMaquillaje.obtenerTipos().
* FragmentoVertical (Principal.Fragmentos): Muestra el catalogo en un RecyclerView vertical, abre los dialogos de alta/edicion/borrado y notifica los cambios al adaptador.
* DialogoMaquillaje (Principal.Dialogos): DialogFragment reutilizable para crear o editar un maquillaje con Spinner de categorias, validacion de campos y callback alGuardar.
* DialogoEliminar (Principal.Dialogos): DialogFragment de confirmacion que muestra el nombre del producto a eliminar y ejecuta alConfirmar al aceptar.

---

## Configuracion y ejecucion

1. Clona el repositorio y abre el proyecto en Android Studio.
2. Asegurate de contar con el archivo google-services.json configurado en el modulo app y tener habilitado Email/Password en Firebase Authentication.
3. Sincroniza el proyecto con Gradle y ejecuta la aplicacion en un emulador o dispositivo fisico Android.
