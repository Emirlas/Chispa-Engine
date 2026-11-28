package com.chispa.engine.core

import com.badlogic.gdx.graphics.Color

class Proyecto(
    val formato: Int,
    val tipo: String,
    val nombre: String,
    val ancho: Float,
    val alto: Float,
    val orientacion: String,
    val escenaInicial: String,
    val variables: Map<String, Float>,
    val mostrarVariables: Boolean,
    val mostrarDebug: Boolean
)

class Bloque(
    val tipo: String,
    val num: Map<String, Float>,
    val txt: Map<String, String>,
    val sub: Map<String, Bloque>,
    val cuerpo: List<Bloque>,
    val sino: List<Bloque>
) {
    fun n(nombre: String): Float = num[nombre] ?: 0f
    fun t(nombre: String): String = txt[nombre] ?: ""
}

class Script(val evento: String, val param: String, val bloques: List<Bloque>)

class Objeto(
    val id: String,
    val nombre: String,
    val color: Color,
    val imagen: String?,
    val disfraces: List<String>,
    var disfraz: Int,
    val texto: String?,
    val tamTexto: Float,
    val alinTexto: String,
    val estiloTexto: String,
    val fuenteTexto: String,
    val anchoBase: Float,
    val altoBase: Float,
    var x: Float,
    var y: Float,
    var escala: Float,
    var rotacion: Float,
    var visible: Boolean,
    val capa: Int,
    val scripts: List<Script>,
    var esClon: Boolean = false,
    var eliminado: Boolean = false,
    var animIntervalo: Float = 0f,
    var animAcum: Float = 0f
)

class Escena(
    val id: String,
    val nombre: String,
    val fondo: Color,
    val objetos: MutableList<Objeto>
)
