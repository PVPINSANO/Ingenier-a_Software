classDiagram
 Estudiante "1" -- "*" Alerta : genera

 
 Estudiante "1" -- "*" RegistroAsistencia : registra

 
 Docente "1" -- "*" Asignatura : dicta

 
 Asignatura "1" -- "*" RegistroAsistencia : contiene

 
 class Estudiante {
 
 +Long idEstudiante
 
 +String codigo
 
 +double promedioAcumulado
 
 }
 class Alerta {
 
 +Long idAlerta
 
 +String tipoAlerta
 
 +LocalDateTime fechaGeneracion
 }







 
