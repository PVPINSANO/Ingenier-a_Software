# PRODUCT BACKLOG
## SATE-UNIAJC – Equipo Máster Minds

El Product Backlog reúne las funcionalidades previstas para el sistema y describe las necesidades de sus usuarios mediante historias de usuario y criterios de aceptación.



# HU-01. Acceso al sistema

**Como** usuario registrado,  
**quiero** ingresar utilizando mi correo institucional y contraseña,  
**para** acceder a las opciones correspondientes a mi perfil.

### Criterios de aceptación

**Escenario 1: Acceso autorizado**

- Dado que el usuario tiene una cuenta activa.
- Cuando introduce correctamente sus credenciales.
- Entonces el sistema permite el ingreso y muestra las funcionalidades de su rol.

**Escenario 2: Datos incorrectos**

- Dado que el usuario se encuentra en el formulario de acceso.
- Cuando introduce un correo o contraseña que no corresponde a una cuenta válida.
- Entonces el sistema rechaza el ingreso y presenta un mensaje informativo.

### Validaciones
- Comprobar que el correo y la contraseña hayan sido ingresados.
- Verificar que las credenciales correspondan a un usuario registrado.
- Identificar correctamente el perfil del usuario.



# HU-02. Recuperación de contraseña

**Como** usuario del sistema,  
**quiero** recuperar mi contraseña mediante mi correo institucional,  
**para** restablecer el acceso cuando no recuerde mis datos de ingreso.

### Criterios de aceptación

**Escenario 1: Solicitud de recuperación**

- Dado que el usuario está en la pantalla de inicio de sesión.
- Cuando selecciona la opción de recuperar contraseña e introduce su correo institucional.
- Entonces el sistema verifica la cuenta y, si corresponde, envía un enlace temporal de recuperación.

**Escenario 2: Correo no registrado**

- Dado que se solicita recuperar una cuenta.
- Cuando el correo ingresado no corresponde a una cuenta registrada.
- Entonces el sistema informa que no puede procesar la solicitud.

### Validaciones
- Comprobar el formato del correo.
- Verificar que la cuenta exista.
- Validar el token temporal antes de permitir el cambio de contraseña.



# HU-03. Control de permisos según el perfil

**Como** administrador del sistema,  
**quiero** que las funcionalidades estén restringidas de acuerdo con los roles,  
**para** que cada usuario utilice únicamente las opciones que le corresponden.

### Criterios de aceptación

**Escenario 1: Acceso permitido**

- Dado que un usuario tiene una sesión activa.
- Cuando ingresa a una funcionalidad autorizada para su perfil.
- Entonces el sistema permite realizar la operación.

**Escenario 2: Acceso restringido**

- Dado que un estudiante intenta ingresar a una función exclusiva de docentes.
- Cuando el sistema verifica sus permisos.
- Entonces se rechaza la solicitud y se informa que no cuenta con autorización.

### Validaciones
- Comprobar los roles de estudiante, docente y director.
- Verificar los permisos antes de ejecutar una operación.
- Impedir que una modificación de los datos de sesión conceda privilegios adicionales.



# HU-04. Registro de asistencia

**Como** docente,  
**quiero** registrar la asistencia de los estudiantes en cada clase,  
**para** mantener actualizado su historial de participación académica.

### Criterios de aceptación

**Escenario 1: Registro de asistencia**

- Dado que el docente tiene seleccionada una asignatura y un estudiante.
- Cuando marca la opción de asistencia.
- Entonces el sistema guarda el registro junto con su fecha.

**Escenario 2: Registro de inasistencia**

- Dado que el estudiante no se encuentra presente.
- Cuando el docente selecciona la opción de inasistencia.
- Entonces el sistema almacena el registro correspondiente.

### Validaciones
- Verificar que el estudiante pertenezca a la asignatura.
- Comprobar que la fecha del registro sea válida.
- Evitar que un estudiante tenga dos estados de asistencia para la misma clase.
- Confirmar que el registro quede almacenado correctamente.



# HU-05. Administración de calificaciones

**Como** docente,  
**quiero** ingresar y actualizar las notas de los estudiantes,  
**para** llevar un control de su desempeño en las actividades académicas.

### Criterios de aceptación

**Escenario 1: Registro de calificación**

- Dado que el docente tiene seleccionada una actividad y un estudiante.
- Cuando ingresa una calificación válida.
- Entonces el sistema almacena la nota asociada al estudiante y a la actividad.

**Escenario 2: Calificación pendiente**

- Dado que existe una actividad sin una nota asignada.
- Cuando se realiza el proceso de registro establecido para la actividad.
- Entonces el sistema conserva el tratamiento de nota pendiente definido para el proyecto.

### Validaciones
- Comprobar que la calificación esté dentro de la escala institucional.
- Verificar que la nota corresponda al estudiante y a la actividad seleccionada.
- Evitar asignaciones duplicadas para una misma actividad.
- En el tratamiento de notas vacías se debe conservar la regla del proyecto original: registrar cero cuando se aplique esa condición.



# HU-06. Detección de inasistencias

**Como** director de programa,  
**quiero** identificar a los estudiantes cuyo porcentaje de inasistencia supere el límite establecido,  
**para** reconocer oportunamente posibles dificultades de permanencia académica.

### Criterios de aceptación

**Escenario 1: Inasistencia superior al límite**

- Dado que un estudiante acumula un porcentaje de inasistencia superior al 15 %.
- Cuando el sistema actualiza o revisa sus registros.
- Entonces genera una alerta roja para su seguimiento.

**Escenario 2: Inasistencia dentro del límite**

- Dado que el porcentaje de inasistencia es igual o inferior al 15 %.
- Cuando se ejecuta la evaluación.
- Entonces no se genera una alerta roja por inasistencia.

### Validaciones
- Calcular el porcentaje con base en las clases registradas.
- Generar la alerta roja únicamente cuando el resultado supere el 15 %.
- No generar la alerta roja cuando el resultado sea exactamente 15 % o inferior.
- Mostrar la alerta en la consulta correspondiente.



# HU-07. Identificación de rendimiento académico

**Como** director de programa,  
**quiero** conocer los estudiantes cuyo promedio se encuentre entre 3.0 y 3.4,  
**para** identificar posibles dificultades y promover acciones de acompañamiento.

### Criterios de aceptación

**Escenario 1: Promedio dentro del intervalo de alerta**

- Dado que un estudiante tiene un promedio entre 3.0 y 3.4, incluidos ambos extremos.
- Cuando el sistema realiza la evaluación de sus calificaciones.
- Entonces genera una alerta amarilla.

**Escenario 2: Promedio fuera del intervalo**

- Dado que el promedio del estudiante es inferior a 3.0 o superior a 3.4.
- Cuando el sistema realiza la evaluación.
- Entonces no genera una alerta amarilla por este criterio.

### Validaciones
- Verificar que el promedio se encuentre calculado correctamente.
- Generar alerta amarilla desde 3.0 hasta 3.4 inclusive.
- Comprobar los valores límite 3.0 y 3.4.
- Dar prioridad a la alerta roja si también existe una inasistencia superior al 15 %.



# HU-08. Solicitud de tutorías académicas

**Como** estudiante,  
**quiero** solicitar una tutoría relacionada con una asignatura,  
**para** recibir orientación cuando presente dificultades en mi proceso de aprendizaje.

### Criterios de aceptación

**Escenario 1: Solicitud completada**

- Dado que el estudiante ha ingresado al sistema y tiene disponible la opción de tutorías.
- Cuando selecciona una asignatura y confirma la solicitud.
- Entonces el sistema registra la petición y muestra un mensaje de confirmación.

**Escenario 2: Información incompleta**

- Dado que el estudiante está diligenciando el formulario de solicitud.
- Cuando intenta enviarlo sin seleccionar una asignatura.
- Entonces el sistema impide el registro y solicita completar el dato faltante.

### Validaciones
- Comprobar que el estudiante tenga acceso al módulo.
- Verificar que se haya seleccionado una asignatura.
- Confirmar que la solicitud quede registrada.



# HU-09. Programación y confirmación de citas

**Como** tutor o profesional de acompañamiento,  
**quiero** programar y confirmar citas con los estudiantes asignados,  
**para** organizar las actividades de orientación académica.

### Criterios de aceptación

**Escenario 1: Programación de cita**

- Dado que el profesional ha ingresado al sistema y tiene estudiantes asignados.
- Cuando selecciona un estudiante y establece una fecha y hora disponibles.
- Entonces el sistema registra la cita y confirma su programación.

**Escenario 2: Confirmación de cita**

- Dado que existe una cita previamente programada.
- Cuando el profesional selecciona la opción de confirmar.
- Entonces el sistema actualiza el estado de la cita a confirmada.

### Validaciones
- Comprobar que el estudiante esté asignado al profesional.
- Verificar que la fecha y hora estén disponibles.
- Evitar la programación de citas incompletas.
- Confirmar que el estado de la cita se actualice correctamente.



## Resumen del Product Backlog

 Código  Funcionalidad 

•HU-01 = Acceso al sistema 
• HU-02 = Recuperación de contraseña 
•HU-03 = Control de permisos 
• HU-04 = Registro de asistencia 
• HU-05 = Administración de calificaciones |
• HU-06 = Detección de inasistencias 
• HU-07 = Evaluación del rendimiento 
• HU-08 = Solicitud de tutorías 
• HU-09 = Programación de citas 

