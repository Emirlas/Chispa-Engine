package com.chispa.engine

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.files.FileHandle
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.GlyphLayout
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
import com.badlogic.gdx.utils.Align
import com.chispa.engine.core.TextoDef

class Textos {

    private val basica = BitmapFont()
    private val propias = HashMap<String, BitmapFont>()
    private val generadores = HashMap<String, FreeTypeFontGenerator>()
    private val fallidas = HashSet<String>()
    private val capa = GlyphLayout()

    init {
        basica.setUseIntegerPositions(false)
        basica.region.texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear)
    }



    private fun pasada(batch: SpriteBatch, f: BitmapFont, t: TextoDef, color: Color, dx: Float, dy: Float) {
        val halign = when (t.alin) {
            "izquierda" -> Align.left
            "derecha" -> Align.right
            else -> Align.center
        }
        val conAncho = t.ancho > 0f
        capa.setText(f, t.texto, color, if (conAncho) t.ancho else 0f, if (conAncho) halign else Align.left, conAncho)
        val izq = if (conAncho) t.x - t.ancho / 2f else when (t.alin) {
            "izquierda" -> t.x
            "derecha" -> t.x - capa.width
            else -> t.x - capa.width / 2f
        }
        f.draw(batch, capa, izq + dx, t.y + capa.height / 2f + dy)
    }

    fun liberar() {
        basica.dispose()
        for (f in propias.values) f.dispose()
        for (g in generadores.values) g.dispose()
    }

    private fun fuente(base: FileHandle, nombre: String, px: Int): BitmapFont? {
        if (nombre in fallidas) return null
        val clave = nombre + "@" + px
        val existente = propias[clave]
        if (existente != null) return existente
        try {
            var gen = generadores[nombre]
            if (gen == null) {
                val archivo = if (nombre.isEmpty()) Gdx.files.internal("fuentes/base.ttf") else base.child("assets/fuentes/" + nombre)
                gen = FreeTypeFontGenerator(archivo)
                generadores[nombre] = gen
            }
            val p = FreeTypeFontGenerator.FreeTypeFontParameter()
            p.size = px
            p.minFilter = Texture.TextureFilter.Linear
            p.magFilter = Texture.TextureFilter.Linear
            p.characters = FreeTypeFontGenerator.DEFAULT_CHARS + "\u00e1\u00e9\u00ed\u00f3\u00fa\u00fc\u00f1\u00c1\u00c9\u00cd\u00d3\u00da\u00dc\u00d1\u00bf\u00a1"
            val f = gen.generateFont(p)
            f.setUseIntegerPositions(false)
            propias[clave] = f
            return f
        } catch (ex: Exception) {
            fallidas.add(nombre)
            return null
        }
    }

    fun dibujar(batch: SpriteBatch, base: FileHandle, t: TextoDef, esc: Float) {
        val px = minOf(256, maxOf(8, Math.round(maxOf(1f, t.tam * esc) / 4f) * 4))
        var f = fuente(base, t.fuente, px)
        if (f == null && t.fuente.isNotEmpty()) f = fuente(base, "", px)
        val usar: BitmapFont
        if (f != null) {
            usar = f
            usar.data.setScale(t.tam / px)
        } else {
            usar = basica
            usar.data.setScale(t.tam / 15f)
        }
        val d = t.tam / 20f
        when (t.estilo) {
            "sombra" -> pasada(batch, usar, t, Color(0f, 0f, 0f, 0.7f), d, -d)
            "contorno" -> {
                pasada(batch, usar, t, Color.BLACK, d, 0f)
                pasada(batch, usar, t, Color.BLACK, -d, 0f)
                pasada(batch, usar, t, Color.BLACK, 0f, d)
                pasada(batch, usar, t, Color.BLACK, 0f, -d)
            }
        }
        pasada(batch, usar, t, t.color, 0f, 0f)
        if (t.estilo == "negrita") pasada(batch, usar, t, t.color, d, 0f)
    }
}
