# SATE-UNIAJC
## Documentación general del sistema

**Equipo:** Máster Minds  
**Institución:** Institución Universitaria Antonio José Camacho

## 1. Presentación

SATE-UNIAJC es un sistema orientado al seguimiento del desempeño académico de los estudiantes. Su funcionamiento se basa en la recopilación y consulta de información relacionada con la asistencia y las calificaciones, con el propósito de identificar situaciones que puedan afectar el proceso formativo.

La herramienta busca facilitar el trabajo de docentes y directivos mediante la centralización de los registros y la generación de alertas que permitan reconocer oportunamente a los estudiantes que necesitan acompañamiento.

## 2. Propósito

Proporcionar una herramienta que permita consultar el comportamiento académico de los estudiantes, identificar porcentajes elevados de inasistencia y reconocer promedios que requieran atención.

## 3. Funcionalidades principales

- Inicio de sesión mediante correo institucional y contraseña.
- Recuperación de acceso mediante correo electrónico.
- Administración de permisos según el perfil del usuario.
- Registro diario de asistencia.
- Administración de calificaciones.
- Consulta de alertas académicas.
- Solicitud de tutorías por parte de los estudiantes.
- Programación y confirmación de citas de acompañamiento.

## 4. Reglas de evaluación de alertas

| Clasificación | Condición |
|---|---|
| Alerta roja | Porcentaje de inasistencia superior al 15 %. |
| Alerta amarilla | Promedio académico entre 3.0 y 3.4, incluidos ambos valores. |
| Sin alerta | No se cumple ninguna de las condiciones anteriores. |

**Prioridad:** si un estudiante presenta simultáneamente las dos condiciones, se mostrará la alerta roja.

El porcentaje de inasistencia se obtiene relacionando las clases a las que el estudiante no asistió con el total de clases registradas.

## 5. Perfiles de usuario

**Docente:** registra la asistencia y las calificaciones de los estudiantes.

**Estudiante:** consulta su información académica y puede solicitar tutorías.

**Director de programa:** revisa las alertas y realiza seguimiento a los estudiantes que requieren atención.

**Tutor o profesional de acompañamiento:** administra y confirma las citas de orientación asignadas.

## 6. Tecnologías utilizadas

- Java: desarrollo de la lógica principal.
- Maven: administración de dependencias y construcción del proyecto.
- HTML: organización de los elementos de la interfaz.
- CSS: presentación visual.
- JavaScript: comportamiento e interacción de la interfaz.

## 7. Organización del desarrollo

El proyecto se documenta mediante archivos Markdown y diagramas Mermaid, que permiten representar los procesos, requisitos y componentes del sistema.

La planificación de funcionalidades se organiza a través de historias de usuario y criterios de aceptación.

## 8. Resultado esperado

Se espera disponer de una herramienta que facilite el seguimiento académico, reduzca las tareas manuales de consulta y permita reconocer a tiempo situaciones que puedan requerir apoyo institucional.

## 9. Equipo responsable

**Máster Minds**

*Soluciones que construyen el futuro.*
