# Chispa Engine

**Hacé tu juego, donde estés.**

![Build APK](https://github.com/Emirlas/Chispa-Engine/actions/workflows/build.yml/badge.svg)
![Licencia](https://img.shields.io/badge/licencia-Apache%202.0-blue.svg)
![Estado](https://img.shields.io/badge/estado-en%20desarrollo-orange.svg)

<p align="center"><img src="docs/logo.png" alt="Logo de Chispa Engine" width="180"></p>

Chispa Engine es un motor de videojuegos 2D para **crear juegos directamente desde el celular**, sin computadora. Se programa con bloques, se prueba al instante y se exporta como un **APK instalable**. Su prioridad es la **accesibilidad**: que funcione en dispositivos modestos, sin cuentas y sin conexión.

> **Estado:** versión 0.3, en desarrollo activo. Ya se puede hacer, probar y exportar un juego completo desde el teléfono. Pueden cambiar cosas entre versiones.

## Principios

- **Accesible:** apunta a Android 8 o superior y a teléfonos de pocos recursos.
- **Sin barreras:** funciona sin conexión y sin cuentas.
- **Español primero**, con la idea de sumar más idiomas.
- **Licencia permisiva:** los juegos hechos con el motor son de quien los crea.
- **2D primero, 3D después.** El archivo de proyecto ya incluye el campo `tipo` para dejar la puerta abierta.

## Qué se puede hacer hoy

**Todo desde la app, en el teléfono:**

- **Proyectos:** crear, duplicar, borrar, importar y compartir como archivo `.chispa` (sirve de copia de seguridad). Vienen con plantillas listas: *Clicker*, *Pelota que rebota* y *Esquivar obstáculos*.
- **Escenas:** varias por proyecto; renombrar, duplicar y borrar; elegir la escena inicial y probar la que estás editando.
- **Objetos:** color o imagen de tu galería, tamaño, escala, rotación, capas, visibilidad y **disfraces** (varias imágenes por objeto, con animación).
- **Textos:** posición exacta, color, tamaño, alineación, estilo (normal, negrita, sombra, contorno), fuentes `.ttf` propias y variables dentro del texto con `{nombre}`.
- **Vista de la escena:** arrastrar, escalar y rotar objetos con el dedo, cuadrícula, duplicar, borrar, cambiar capas y **deshacer**.
- **Scripts por bloques:** lista vertical con sangría (no hace falta encajar piezas), bloques anidados, condiciones y valores calculados.
- **Juego:** eventos táctiles, variables que se crean solas, mensajes entre objetos, colisiones, **clones**, escala en tiempo real, temporizadores, sonidos, **música de fondo**, **datos guardados** (récords) y cambio de escena.
- **Pantalla horizontal o vertical**, a elección por proyecto.
- **Exportar un APK instalable** con el nombre y el ícono de tu juego, listo para compartir. Un juego exportado también funciona sin conexión.

El intérprete corre a **60 pasos por segundo fijos**, así que un juego se comporta igual en un teléfono lento y en uno rápido.

## Probarlo

1. Entrá a la sección **Releases** de este repositorio y bajá el archivo `.apk` de la última versión.
2. Abrilo en el teléfono. Android te va a pedir permiso para instalar desde esa fuente.
3. Abrí **Chispa Engine**, tocá **+ Nuevo proyecto**, elegí una plantilla y listo.

También hay compilaciones de cada cambio en la pestaña **Actions** (sección *Artifacts*, viene dentro de un ZIP).

> **Importante:** a partir de la versión 0.3 el APK se firma siempre con la misma clave, así que las versiones nuevas se instalan **encima** de la anterior sin perder tus proyectos. Si venís de una compilación vieja, antes de instalar compartí tus proyectos como `.chispa` y desinstalá la app una sola vez.

## Primeros pasos

1. **+ Nuevo proyecto** y elegí una plantilla (o *En blanco*).
2. Tocá **Editar**. Desde ahí agregás objetos, escenas, sonidos y música, y abrís la **Vista de la escena** para acomodar todo con el dedo.
3. Tocá un objeto y entrá a **Scripts** para programarlo con bloques. Cada script empieza con un evento (por ejemplo *Al tocar este objeto*).
4. **Jugar** para probar. **Exportar APK** para obtener el juego instalable.

La lista completa de bloques está en [`docs/bloques.md`](docs/bloques.md).

## Formato de proyecto

Los proyectos son carpetas con archivos JSON simples:

- `proyecto.json`: nombre, tipo (`2D`), pantalla y orientación, escena inicial y variables globales.
- `escenas/<id>.json`: fondo y lista de objetos con sus scripts.
- `assets/imagenes`, `assets/sonidos`, `assets/fuentes`: tus recursos.
- `icono.png`: ícono opcional del juego exportado.

Reglas de coordenadas: el origen `(0, 0)` está en el centro de la pantalla, el eje Y apunta hacia arriba y los ángulos crecen en sentido antihorario (0° apunta a la derecha). La pantalla virtual es de 1280 × 720 (horizontal) o 720 × 1280 (vertical) y se adapta a cada teléfono.

## Limitaciones conocidas

- Los choques y el sensor *tocando objeto* usan cajas rectangulares, y todavía no hay física ni cámara que se desplace.
- Los juegos exportados incluyen el motor completo, así que pesan varios MB.
- Los APK solo traen librerías para procesadores ARM (los teléfonos actuales). No funcionan en emuladores de PC.
- La firma de los juegos exportados queda ligada al teléfono que los exportó: para actualizar un juego instalado hay que exportarlo desde el mismo teléfono.

## Estructura del repositorio

- `app/src/main/kotlin/com/chispa/engine/`: la app (gestor de proyectos, editores, exportador) y el motor.
  - `core/`: modelo del proyecto, lectura de JSON, intérprete de bloques.
- `app/src/main/assets/`: proyecto de ejemplo, plantillas y fuente base.
- `docs/`: documentación y logo.
- `.github/workflows/`: compilación del APK y publicación de versiones.

## Compilar

El APK se compila automáticamente en cada cambio a `main` con GitHub Actions. Para compilar localmente hace falta JDK 17 y Gradle 8.9:

```
gradle assembleDebug
```

## Créditos

- Construido con [libGDX](https://libgdx.com/) (Apache 2.0).
- Tipografía base: [Roboto](https://github.com/googlefonts/roboto) (Apache 2.0).
- Firma de los APK exportados con [apksig](https://android.googlesource.com/platform/tools/apksig/) (Apache 2.0).
- Inspirado en la experiencia de Pocket Code y Scratch. Chispa Engine **no contiene código ni recursos de esos proyectos**, y sus nombres pertenecen a sus respectivos dueños.

## Licencia

Apache 2.0. Ver el archivo `LICENSE`.
