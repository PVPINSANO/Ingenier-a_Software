```mermaid
classDiagram
    Estudiante "1" --> "0..*" RegistroAsistencia
    Estudiante "1" --> "0..*" Nota : actividades
    Estudiante "1" <-- "0..*" Alerta
    class Estudiante {
        codigo
        nombre
        promedio
    }
    class Nota {
        actividad
        valor
    }
    class RegistroAsistencia {
        fecha
        presente
    }
    class Alerta {
        tipo
        fechaGeneracion
    }
```



 
