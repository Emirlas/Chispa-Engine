package com.chispa.engine

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Preferences
import com.badlogic.gdx.files.FileHandle
import com.badlogic.gdx.audio.Music
import com.badlogic.gdx.audio.Sound
import com.badlogic.gdx.graphics.Texture
import com.chispa.engine.core.Almacen

class Recursos(private val base: FileHandle) : Almacen {

    private val texturas = HashMap<String, Texture>()
    private val sonidos = HashMap<String, Sound>()
    private val fallidos = HashSet<String>()

    fun textura(nombre: String?): Texture? {
        if (nombre == null || nombre in fallidos) return null
        var t = texturas[nombre]
        if (t == null) {
            try {
                t = Texture(base.child("assets/imagenes/" + nombre))
                val filtro = if (maxOf(t.width, t.height) <= 64) Texture.TextureFilter.Nearest else Texture.TextureFilter.Linear
                t.setFilter(filtro, filtro)
                texturas[nombre] = t
            } catch (ex: Exception) {
                fallidos.add(nombre)
                return null
            }
        }
        return t
    }

    fun reproducir(lista: MutableList<String>) {
        for (n in lista) {
            if (n in fallidos) continue
            var s = sonidos[n]
            if (s == null) {
                try {
                    s = Gdx.audio.newSound(base.child("assets/sonidos/" + n))
                    sonidos[n] = s
                } catch (ex: Exception) {
                    fallidos.add(n)
                }
            }
            s?.play()
        }
        lista.clear()
    }

    fun liberar() {
        for (t in texturas.values) t.dispose()
        for (s in sonidos.values) s.dispose()
        musica?.dispose()
    }

    private var musica: Music? = null
    private var musicaActual = ""
    private var volMusica = 1f
    private var sonabaAntes = false
    private val prefs: Preferences by lazy { Gdx.app.getPreferences("chispa_" + base.path().replace("/", "_")) }

    override fun guardar(clave: String, valor: Float) {
        prefs.putFloat(clave, valor)
        prefs.flush()
    }

    override fun cargar(clave: String): Float? {
        return if (prefs.contains(clave)) prefs.getFloat(clave) else null
    }

    fun ordenMusica(orden: String) {
        try {
            if (orden.startsWith("play:")) {
                val n = orden.substring(5)
                if (n == musicaActual && musica?.isPlaying == true) return
                musica?.stop()
                musica?.dispose()
                val m = Gdx.audio.newMusic(base.child("assets/sonidos/" + n))
                m.isLooping = true
                m.volume = volMusica
                m.play()
                musica = m
                musicaActual = n
            } else if (orden == "stop") {
                musica?.stop()
                musica?.dispose()
                musica = null
                musicaActual = ""
            } else if (orden.startsWith("vol:")) {
                volMusica = orden.substring(4).toFloatOrNull() ?: 1f
                musica?.volume = volMusica
            }
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    fun pausar(pausa: Boolean) {
        val m = musica ?: return
        if (pausa) {
            sonabaAntes = m.isPlaying
            m.pause()
        } else if (sonabaAntes) {
            m.play()
        }
    }
}
