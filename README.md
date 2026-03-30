# 📅**Medical Appointment System - Hospital General CUA**
## 📝**Descripción del Proyecto**
Este proyecto fue desarrollado como parte de un examen parcial de Ingeniería de Sistemas (9° Semestre). El reto consistió en diseñar e implementar una solución móvil funcional para un consultorio médico, priorizando la integridad de los datos, la usabilidad (UX) y el cumplimiento de reglas de negocio estrictas.

La aplicación guía al usuario a través de un flujo de tres etapas: registro de datos personales, selección de agenda laboral y confirmación final de la cita.

## 🚀**Características Principales**
1. **Formulario con Validación en Tiempo Real**
   * **Control de Identidad**: Validación de campos obligatorios.
   * **Integridad Numérica**: El campo de teléfono está restringido mediante KeyboardOptions y lógica de filtrado para aceptar exactamente 10 dígitos, evitando errores comunes de entrada.

2. Gestión de Agenda con Reglas de Negocio
   * **Selector de Fecha**: Implementación de DatePicker de Material 3.
   * **Restricción Horaria**: El sistema valida que las citas se agenden únicamente entre las 06:00 AM y 06:00 PM. Si el usuario intenta seleccionar una hora fuera de este rango, el sistema bloquea la confirmación y emite una alerta visual.

3. **Navegación y Persistencia de Datos**
   * Uso de NavHost y NavController para una transición fluida.
   * Implementación de limpieza de caracteres especiales en rutas para evitar errores de compilación en el intercambio de datos entre pantallas.

## **Stack Tecnológico y Dependencias**
* ![Android](https://img.shields.io/badge/Android-3DDC84?style=flat&logo=android&logoColor=white) **Android Studio:** Entorno de desarrollo 
* ![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=flat&logo=kotlin&logoColor=white) **Lenguaje**: Kotlin
* ![UI](https://img.shields.io/badge/UI-Material%20Design%203-795548?style=flat&logo=materialdesign) **UI**: Jetpack Compose con Material Design 3.
* ![Architecture](https://img.shields.io/badge/Architecture-MVVM%20/%20State%20Hoisting-orange?style=flat&logo=architecture) **Arquitectura**: Patrón de State Hoisting para garantizar un flujo de datos unidireccional y predecible.

## 🛠️**Configuración del Entorno**
Para el soporte de la iconografía extendida de Material Design utilizada en los selectores de tiempo, se integró la siguiente dependencia en el build.gradle.kts:
```
  Kotlin
```
```
  dependencies {
      // Requerido para Icons.Default.Timer y otros iconos de la familia Material
      implementation("androidx.compose.material:material-icons-extended")
  }
```
## 📐**Decisiones de Diseño (Arquitectura de UI)**
  * **Reactividad**: Los botones de acción se habilitan dinámicamente (enabled = state.isValid) solo cuando el estado de la pantalla cumple con los requisitos mínimos de información.
  
  * **UX Centrada en el Paciente**: Se utilizó un Scaffold con una TopAppBar persistente para mantener la identidad del Hospital General CUA visible en todo momento.
  
  * **Gestión de Navegación**: Se implementó popUpTo con inclusive = true al finalizar el proceso, asegurando que el usuario no pueda regresar a la pantalla de confirmación mediante el botón físico de "Atrás", evitando duplicidad de registros.

## 👨‍💻**Autores**
  * **Uberto De aguas Manga**
    * **Estudiante de 9° Semestre de Ingeniería de Sistemas**
    * **Enfoque en Ciberseguridad, Desarrollo Android & .Net**
  * **Francisco Salas Camargo**
    * **Estudiante de 9° Semestre de Ingeniería de Sistemas**
    * **Enfoque en Desarrollo Android**
