# 📱 FinalProject Copilot - App de Noticias

Una aplicación Android moderna desarrollada con **Jetpack Compose** que muestra las últimas noticias
de tecnología utilizando la API de NewsAPI.

## ✨ Características

- 📰 **Noticias en tiempo real** - Obtiene las últimas noticias de tecnología
- 🎨 **Interfaz moderna** - Desarrollada con Jetpack Compose y Material Design 3
- 🌙 **Modo oscuro** - Soporte completo para tema claro y oscuro
- 🔄 **Arquitectura MVVM** - Patrón arquitectónico moderno con StateFlow
- 🌐 **API REST** - Integración con NewsAPI usando Retrofit
- 🔐 **Seguridad** - API key almacenada de forma segura usando BuildConfig
- 🖼️ **Carga de imágenes** - Visualización de imágenes con Coil
- ⚡ **Rendimiento optimizado** - LazyColumn para listas eficientes

## 🏗️ Arquitectura

```
📦 com.example.finalproject_copilot
├── 📁 model/              # Modelos de datos (Article, NewsResponse)
├── 📁 network/            # Servicios de red (Retrofit, API)
├── 📁 viewmodel/          # ViewModels y estados UI
├── 📁 ui/
│   ├── 📁 components/     # Componentes reutilizables
│   ├── 📁 screens/        # Pantallas principales
│   ├── 📁 theme/          # Tema y estilos
│   └── 📁 preview/        # Datos de vista previa
└── 📁 util/              # Utilidades y constantes
```

## 🛠️ Tecnologías Utilizadas

- **Kotlin** - Lenguaje de programación principal
- **Jetpack Compose** - UI toolkit moderno
- **Material Design 3** - Sistema de diseño
- **MVVM Architecture** - Patrón arquitectónico
- **StateFlow** - Manejo de estado reactivo
- **Retrofit** - Cliente HTTP para APIs REST
- **Gson** - Serialización/deserialización JSON
- **Coil** - Carga de imágenes asíncrona
- **Version Catalog** - Gestión centralizada de dependencias

## 🚀 Configuración y Ejecución

### Requisitos Previos

- **Android Studio** Hedgehog (2023.1.1) o superior
- **JDK 11** o superior
- **Android SDK** con API level 24+
- **Conexión a Internet** para obtener noticias

### 1. Clonación del Proyecto

```bash
git clone https://github.com/tu-usuario/FinalProject_Copilot.git
cd FinalProject_Copilot
```

### 2. Configuración de API Key

1. **Obtén tu API Key:**
    - Visita [NewsAPI.org](https://newsapi.org/)
    - Crea una cuenta gratuita
    - Copia tu API key desde el dashboard

2. **Configura el archivo local.properties:**
   ```properties
   # En el archivo local.properties (raíz del proyecto)
   sdk.dir=/ruta/a/tu/android/sdk
   
   # Agrega tu API key aquí
   NEWS_API_KEY=tu_api_key_aqui
   ```

### 3. Construcción del Proyecto

```bash
# Desde la terminal
./gradlew clean build

# O usar Android Studio:
# Build > Clean Project
# Build > Rebuild Project
```

### 4. Ejecución de la Aplicación

1. **Conecta un dispositivo Android** o inicia un **emulador**
2. **Ejecuta la aplicación** desde Android Studio:
    - Click en el botón ▶️ Run
    - O usa `Shift + F10`

## 📱 Funcionalidades de la App

### 🏠 Pantalla Principal

- **Lista de noticias** de tecnología
- **Imágenes** de cada artículo
- **Información** del autor y fuente
- **Fecha** de publicación
- **Pull-to-refresh** para actualizar contenido

### 🔄 Estados de la UI

- **Loading** - Indicador de carga mientras obtiene datos
- **Success** - Lista de artículos con información completa
- **Error** - Mensaje de error con botón de reintento

### 🎨 Diseño Responsivo

- **Material Design 3** con colores dinámicos
- **Modo oscuro** automático
- **Animaciones** fluidas entre estados
- **Layouts adaptativos** para diferentes tamaños de pantalla

## 🔧 Configuración Avanzada

### Variables de Entorno para CI/CD

```bash
# Para pipelines de CI/CD
echo "NEWS_API_KEY=$NEWS_API_KEY" >> local.properties
```

### Configuración por Build Type

```kotlin
// En app/build.gradle.kts
buildTypes {
    debug {
        buildConfigField("String", "NEWS_API_KEY", "\"${getLocalProperty("NEWS_API_KEY_DEBUG")}\"")
    }
    release {
        buildConfigField("String", "NEWS_API_KEY", "\"${getLocalProperty("NEWS_API_KEY_PROD")}\"")
    }
}
```

## 📋 Scripts Útiles

```bash
# Limpiar proyecto
./gradlew clean

# Ejecutar tests
./gradlew test

# Generar APK de debug
./gradlew assembleDebug

# Generar APK de release
./gradlew assembleRelease

# Verificar dependencias
./gradlew dependencies
```

## 🐞 Solución de Problemas

### Error: "Unresolved reference BuildConfig"

```bash
# Solución: Construir el proyecto para generar BuildConfig
./gradlew build
```

### Error: "NEWS_API_KEY not found"

```bash
# Verifica que local.properties contenga:
NEWS_API_KEY=tu_api_key_aqui
```

### Error de conexión de red

- Verifica tu conexión a Internet
- Confirma que la API key sea válida
- Revisa los logs de Android Studio

## 📝 Estructura de Datos

### Modelo de Artículo

```kotlin
data class Article(
    val source: Source,           // Fuente de la noticia
    val author: String?,          // Autor del artículo
    val title: String,            // Título
    val description: String?,     // Descripción breve
    val imageUrl: String?,        // URL de la imagen
    val publishedAt: String,      // Fecha de publicación
    val content: String?          // Contenido completo
)
```


## 📞 Contacto

Si tienes preguntas o sugerencias, no dudes en contactarnos:

- **Email**: ext_oescamilla@invex.com

---

## 🎯 Próximas Funcionalidades

- [ ] 🔍 Búsqueda de noticias
- [ ] 📱 Notificaciones push
- [ ] 💾 Favoritos offline
- [ ] 🔗 Compartir artículos
- [ ] 🌐 Múltiples idiomas
- [ ] 📊 Categorías personalizadas

**¡Gracias por usar FinalProject Copilot!** 🚀