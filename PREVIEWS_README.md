# Previews de Composables - FinalProject_Copilot

Este documento describe todas las previews de Compose agregadas al proyecto para facilitar el
desarrollo y testing de la UI.

## 📋 Resumen de Previews

### 🔧 ArticleRowView Component

**Ubicación:** `app/src/main/java/com/example/finalproject_copilot/ui/components/ArticleRowView.kt`

- **ArticleRowViewPreview**: Vista básica de un artículo con imagen
- **ArticleRowViewWithoutImagePreview**: Artículo sin imagen para probar el layout alternativo
- **ArticleRowViewLongTextPreview**: Artículo con texto largo para probar el truncamiento
- **ArticleRowViewDarkPreview**: Vista en modo oscuro

### 📱 NewsView Screen

**Ubicación:** `app/src/main/java/com/example/finalproject_copilot/ui/screens/NewsView.kt`

- **NewsViewLoadingPreview**: Estado de carga con CircularProgressIndicator
- **NewsViewSuccessPreview**: Lista exitosa de artículos con datos de ejemplo
- **NewsViewErrorPreview**: Estado de error con mensaje y botón de reintento
- **NewsViewSuccessDarkPreview**: Vista exitosa en modo oscuro
- **NewsViewEmptyPreview**: Lista vacía para probar el comportamiento sin datos

### 🎨 Theme Previews

**Ubicación:** `app/src/main/java/com/example/finalproject_copilot/ui/theme/Theme.kt`

- **ThemeLightPreview**: Demostración del tema claro con diferentes componentes
- **ThemeDarkPreview**: Demostración del tema oscuro con diferentes componentes

## 🗂️ Datos de Ejemplo

**Ubicación:** `app/src/main/java/com/example/finalproject_copilot/ui/preview/PreviewData.kt`

Se creó un objeto centralizado `PreviewData` que contiene:

- `sampleSources`: Lista de fuentes de noticias de ejemplo
- `sampleArticle`: Artículo básico con imagen
- `sampleArticleWithoutImage`: Artículo sin imagen
- `sampleArticleWithLongText`: Artículo con texto largo para probar truncamiento
- `sampleArticleList`: Lista completa de artículos para probar listas

## 🎯 Beneficios

### 1. **Desarrollo más rápido**

- No necesitas ejecutar la app completa para ver cambios en la UI
- Iteración rápida en el diseño de componentes

### 2. **Testing visual**

- Prueba diferentes estados (loading, success, error, empty)
- Verificación de comportamiento con datos largos
- Comparación entre tema claro y oscuro

### 3. **Documentación visual**

- Las previews sirven como documentación viva de los components
- Fácil identificación de casos edge

### 4. **Consistencia**

- Datos de ejemplo centralizados garantizan consistencia
- Reutilización de datos entre diferentes previews

## 🚀 Cómo usar las Previews

### En Android Studio:

1. **Vista de Preview**:
    - Abre cualquier archivo con previews
    - Haz clic en "Split" o "Design" en la esquina superior derecha
    - Verás todas las previews del archivo

2. **Preview interactiva**:
    - Haz clic en el ícono de "play" en cualquier preview
    - Se ejecutará esa preview específica en el dispositivo/emulador

3. **Refrescar Previews**:
    - Usa `Ctrl+Shift+F5` (Windows/Linux) o `Cmd+Shift+F5` (Mac)
    - O haz clic en el botón de refresh en el panel de preview

### Características especiales:

- **showBackground = true**: Muestra un fondo para mejor visualización
- **name = "..."**: Nombres descriptivos para cada preview
- **darkTheme = true**: Previews específicas para modo oscuro

## 📝 Buenas Prácticas Implementadas

1. **Separación de responsabilidades**:
    - Datos de ejemplo en archivo separado
    - Previews específicas para cada caso de uso

2. **Nombrado consistente**:
    - Nombres descriptivos para cada preview
    - Convención clara: `ComponentName + Scenario + Preview`

3. **Cobertura completa**:
    - Estados normales y edge cases
    - Modo claro y oscuro
    - Con y sin datos

4. **Reutilización**:
    - Datos centralizados evitan duplicación
    - Fácil mantenimiento y actualización

## 🔄 Mantenimiento

Para agregar nuevas previews:

1. Usa `PreviewData` para datos consistentes
2. Sigue la convención de nombres establecida
3. Incluye casos edge importantes
4. Agrega preview para modo oscuro cuando sea relevante
5. Actualiza esta documentación

## 📱 Casos de Uso Cubiertos

- ✅ Artículos con imagen
- ✅ Artículos sin imagen
- ✅ Texto largo con truncamiento
- ✅ Estados de carga
- ✅ Estados de error
- ✅ Listas vacías
- ✅ Modo oscuro/claro
- ✅ Diferentes tamaños de contenido

Este sistema de previews proporciona una base sólida para el desarrollo continuo de la UI del
proyecto.