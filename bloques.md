# Referencia de bloques

Cada script de un objeto empieza con un **evento** y sigue con una lista de **bloques**. Esta página lista todo lo que existe, con el nombre interno (el que aparece en los archivos JSON) y sus parámetros.

Cualquier parámetro **numérico** acepta un número fijo o un **valor calculado** (ver [Valores y condiciones](#valores-y-condiciones)).

## Eventos

| Evento | Parámetro | Cuándo ocurre |
|---|---|---|
| `al_iniciar` | — | Al empezar la escena. |
| `al_tocar_pantalla` | — | Al apoyar el dedo en cualquier lugar. |
| `al_tocar_objeto` | — | Al apoyar el dedo sobre este objeto. |
| `al_recibir_mensaje` | nombre del mensaje | Cuando algún objeto envía ese mensaje. |
| `al_colisionar` | nombre del otro objeto | Cuando este objeto empieza a chocar con el otro. |
| `al_empezar_clon` | — | Cuando este objeto nace como clon. |
| `cada_n_segundos` | segundos | Repetidamente, cada ese tiempo. Si el script seguía corriendo, arranca de nuevo. |

## Movimiento y apariencia

| Bloque | Parámetros | Qué hace |
|---|---|---|
| `mover` | `pasos` | Avanza en la dirección en la que apunta el objeto. |
| `ir_a` | `x`, `y` | Salta a esa posición. |
| `mover_hacia` | `x`, `y`, `pasos` | Se acerca a ese punto, hasta `pasos` por vez. |
| `rotar` | `grados` | Gira en sentido antihorario (negativo, horario). |
| `rebotar_borde` | — | Rebota si toca el borde de la pantalla. |
| `mostrar` / `ocultar` | — | Hace visible o invisible al objeto. |
| `cambiar_escala` | `valor` | Suma `valor` a la escala (1 = tamaño normal). |
| `fijar_escala` | `valor` | Fija la escala. |
| `siguiente_disfraz` | — | Pasa al siguiente disfraz. |
| `cambiar_disfraz` | `numero` | Elige el disfraz (1 es el primero). |
| `animar_disfraces` | `segundos` | Cambia de disfraz solo, cada ese tiempo. |
| `detener_animacion` | — | Frena la animación. |

## Control del flujo

| Bloque | Parámetros | Qué hace |
|---|---|---|
| `esperar` | `segundos` | Pausa este script. |
| `repetir` | `veces`, `cuerpo` | Repite los bloques de adentro. |
| `por_siempre` | `cuerpo` | Repite los bloques de adentro sin parar. |
| `si` | `condicion`, `cuerpo`, `sino` | Ejecuta `cuerpo` si se cumple; si no, `sino`. |
| `esperar_hasta` | `condicion` | Pausa hasta que se cumpla. |
| `detener_script` | — | Termina este script. |

## Variables y datos

| Bloque | Parámetros | Qué hace |
|---|---|---|
| `asignar` | `variable`, `valor` | Guarda un valor en la variable. |
| `cambiar` | `variable`, `valor` | Suma `valor` a la variable. |
| `guardar_dato` | `clave`, `valor` | Guarda un número en el teléfono (sobrevive al cerrar el juego). |
| `cargar_dato` | `clave`, `variable` | Carga lo guardado en una variable. Si no hay nada guardado, la deja como estaba. |

Las variables se crean solas al usarlas. Valen 0 hasta que se les asigna algo.

## Texto

| Bloque | Parámetros | Qué hace |
|---|---|---|
| `mostrar_texto` | `texto`, `id`, `x`, `y`, `tamano`, `color`, `alineacion`, `estilo`, `fuente` | Muestra un texto. Con `{nombre}` se inserta el valor de una variable. Con distintos `id` podés mostrar varios a la vez. |
| `borrar_texto` | `id` | Borra el texto con ese `id`. |

`alineacion`: `izquierda`, `centro` o `derecha`. `estilo`: `normal`, `negrita`, `sombra` o `contorno`. `fuente`: un archivo `.ttf` del proyecto (si queda vacío, se usa la fuente base).

## Sonido

| Bloque | Parámetros | Qué hace |
|---|---|---|
| `reproducir_sonido` | `sonido` | Reproduce un efecto una vez. |
| `reproducir_musica` | `musica` | Reproduce música en bucle. Sigue sonando al cambiar de escena. |
| `detener_musica` | — | Frena la música. |
| `volumen_musica` | `valor` | Volumen de 0 a 100. |

Los audios se agregan en **Ajustes → Sonidos del proyecto**. Para la música conviene `.ogg` o `.mp3`.

## Escenas, mensajes y clones

| Bloque | Parámetros | Qué hace |
|---|---|---|
| `ir_a_escena` | `escena` | Cambia de escena. Las variables se conservan. |
| `enviar_mensaje` | `mensaje` | Avisa a todos los objetos con `al_recibir_mensaje` de ese nombre. |
| `crear_clon` | `objeto` | Crea un clon del objeto indicado (vacío = este objeto). Máximo 400 objetos. |
| `borrar_clon` | — | Elimina este clon. |

## Valores y condiciones

| Valor | Parámetros | Resultado |
|---|---|---|
| `var` | `nombre` | El valor de la variable. |
| `suma`, `resta`, `mult`, `div` | `a`, `b` | Operaciones. |
| `mayor`, `menor`, `igual` | `a`, `b` | Comparaciones (verdadero o falso). |
| `y`, `o` | `a`, `b` | Combinan condiciones. |
| `no` | `a` | Invierte una condición. |
| `azar` | `min`, `max` | Un número al azar entre `min` y `max`. |
| `tocando_pantalla` | — | Verdadero mientras haya un dedo apoyado. |
| `toque_x`, `toque_y` | — | Posición del dedo. |
| `temporizador` | — | Segundos desde que empezó la escena. |
| `tocando_objeto` | `objeto` | Verdadero si este objeto choca con el indicado. |

## Ejemplo

Un objeto que suma un punto y salta a un lugar al azar cuando lo tocan:

```json
{
  "evento": { "tipo": "al_tocar_objeto" },
  "bloques": [
    { "tipo": "cambiar", "variable": "puntos", "valor": 1 },
    { "tipo": "ir_a",
      "x": { "tipo": "azar", "min": -500, "max": 500 },
      "y": { "tipo": "azar", "min": -250, "max": 250 } }
  ]
}
```
