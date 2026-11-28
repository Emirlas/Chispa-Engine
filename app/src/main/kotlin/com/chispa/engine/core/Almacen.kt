package com.chispa.engine.core

interface Almacen {
    fun guardar(clave: String, valor: Float)
    fun cargar(clave: String): Float?
}
