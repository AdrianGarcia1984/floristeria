# Floristería Mundo Flor - Automatización de Pruebas

Este proyecto implementa automatización de pruebas usando **Serenity BDD** con **Java** y el patrón **Screenplay**. Permite validar funcionalidades de la aplicación de la floristería mediante pruebas automatizadas, generando reportes detallados.

## Tecnologías utilizadas

- Java 17+
- Gradle
- Serenity BDD (Screenplay, JUnit, WebDriver, REST)
- JUnit 5
- DataFaker, OpenCSV, Jackson
- SLF4J

## Instalación

1. **Clona el repositorio:**
   ```sh
   git clone <URL_DEL_REPOSITORIO>
   cd floristeriamundoflor

## Configuración e instalación

### Configura variables de entorno (opcional)

Puedes usar un archivo `.env` para variables como ambiente, credenciales, etc.

2. **Ejecuta el repositorio:**
   ```sh
   ./gradlew clean test

## Estructura del proyecto
- `src/main/java`: Código fuente principal (páginas, tareas, interacciones, modelos, utilidades).
- `src/test/java`: Clases de prueba.
- `src/test/resources`: Recursos de prueba (features, datos, configuraciones).
- `build.gradle`: Configuración de Gradle.
- `serenity.conf`: Configuración de Serenity BDD.
- `README.md`: Documentación del proyecto.
- `.env`: Variables de entorno (opcional).
- `.gitignore`: Archivos y carpetas a ignorar por Git.

## Ejecución de pruebas
- Ejecuta todas las pruebas:
  ```sh
  ./gradlew clean test
  ```
  
