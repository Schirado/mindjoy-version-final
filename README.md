# MindJoy - Aplicación Android

MindJoy es una aplicación educativa y terapéutica diseñada para personas con autismo, TDA y TDAH. Proporciona herramientas visuales, videos terapéuticos y recursos personalizados para apoyar el aprendizaje y el bienestar.

## Características

- **Autenticación de usuarios**: Sistema completo de registro e inicio de sesión
- **Menú principal**: Selección de condiciones (Autismo, TDA, TDAH)
- **Pictogramas**: Galería de imágenes visuales para facilitar la comunicación
- **Videos terapéuticos**: Selección de videos de relajación y terapia musical
- **Diseño glassmorphism**: Interfaz moderna con efectos de vidrio esmerilado
- **Navegación intuitiva**: Experiencia de usuario fluida y accesible

## Requisitos

- Android Studio Hedgehog (2023.1.1) o superior
- Android SDK 34
- Kotlin 1.9.20 o superior
- Gradle 8.2.0 o superior
- Dispositivo o emulador con Android 7.0 (API 24) o superior

## Instalación

1. **Clonar o descargar el proyecto**
   \`\`\`bash
   git clone <repository-url>
   cd MindJoy
   \`\`\`

2. **Abrir en Android Studio**
   - Abre Android Studio
   - Selecciona "Open an Existing Project"
   - Navega hasta la carpeta del proyecto y selecciónala

3. **Sincronizar Gradle**
   - Android Studio sincronizará automáticamente las dependencias
   - Si no lo hace, haz clic en "Sync Project with Gradle Files"

4. **Agregar recursos de imágenes**
   - Coloca las imágenes necesarias en `app/src/main/res/drawable/`
   - Imágenes requeridas:
     - `logo_mindjoy.png` - Logo de la aplicación
     - `profile_placeholder.png` - Foto de perfil por defecto
     - `autism_icon.png`, `tda_icon.png`, `tdah_icon.png` - Iconos de condiciones
     - Pictogramas: `borrador.png`, `agua.png`, `bano.png`, etc.
     - Miniaturas de videos: `meditation_thumb.png`, `therapy_thumb.png`

5. **Ejecutar la aplicación**
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en el botón "Run" (▶) en Android Studio
   - Selecciona el dispositivo de destino

## Estructura del Proyecto

\`\`\`
app/
├── src/
│   ├── main/
│   │   ├── java/com/mindjoy/app/
│   │   │   ├── activities/          # Actividades de la app
│   │   │   │   ├── LoginActivity.kt
│   │   │   │   ├── RegisterActivity.kt
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── AutismMenuActivity.kt
│   │   │   │   ├── PictogramsActivity.kt
│   │   │   │   └── VideoPlayerActivity.kt
│   │   │   ├── adapters/            # Adaptadores RecyclerView
│   │   │   │   ├── PictogramAdapter.kt
│   │   │   │   └── VideoAdapter.kt
│   │   │   └── models/              # Modelos de datos
│   │   │       ├── Pictogram.kt
│   │   │       ├── TherapyVideo.kt
│   │   │       └── Condition.kt
│   │   ├── res/
│   │   │   ├── layout/              # Archivos de diseño XML
│   │   │   ├── drawable/            # Recursos gráficos
│   │   │   ├── values/              # Colores, estilos, strings
│   │   │   └── mipmap/              # Iconos de la app
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
└── build.gradle.kts
\`\`\`

## Dependencias Principales

- **AndroidX Core KTX**: Extensiones de Kotlin para Android
- **Material Components**: Componentes de diseño Material Design
- **ConstraintLayout**: Sistema de diseño flexible
- **RecyclerView**: Listas eficientes y reciclables
- **CardView**: Tarjetas con elevación y esquinas redondeadas
- **YouTube Player**: Reproductor de videos de YouTube embebido
- **Glide**: Carga y caché de imágenes

## Configuración de YouTube Player

Para reproducir videos de YouTube, la aplicación utiliza la biblioteca `android-youtube-player`. Los videos se cargan mediante sus IDs de YouTube:

- Video de meditación: `kdNV86dFSvA`
- Video de terapia musical: `tN9vJnGyHEc`

## Personalización

### Cambiar colores
Edita `app/src/main/res/values/colors.xml` para modificar la paleta de colores.

### Agregar pictogramas
1. Agrega las imágenes a `res/drawable/`
2. Actualiza la lista en `PictogramsActivity.kt`

### Agregar videos
1. Agrega las miniaturas a `res/drawable/`
2. Actualiza la lista en `VideoPlayerActivity.kt` con los IDs de YouTube

## Solución de Problemas

### Error de sincronización de Gradle
- Verifica tu conexión a internet
- Limpia el proyecto: `Build > Clean Project`
- Reconstruye: `Build > Rebuild Project`

### Imágenes no se muestran
- Verifica que las imágenes estén en `res/drawable/`
- Asegúrate de que los nombres coincidan con los del código
- Usa solo minúsculas y guiones bajos en nombres de archivos

### Videos no se reproducen
- Verifica la conexión a internet
- Asegúrate de que los IDs de YouTube sean correctos
- Comprueba los permisos de internet en AndroidManifest.xml

## Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## Contacto

Para preguntas o soporte, contacta al equipo de desarrollo de MindJoy.

## Créditos

Desarrollado por el equipo de MindJoy para apoyar a personas con autismo, TDA y TDAH.
