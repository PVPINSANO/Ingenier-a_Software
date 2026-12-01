```mermaid
sequenceDiagram
 autonumber
 actor Docente as Docente / Sistema
 participant Controller as EstudianteController
 participant Gestor as GestorAlertas
 participant Evaluador as EvaluadorInasistencia
 participant Notificador as ServicioNotificacion
participant Repo as EstudianteRepository
 Docente->>Controller: registrarAsistencia(idEstudiante, fecha, esPresente)
 Controller->>Repo: buscarEstudiantePorId(idEstudiante)
 Repo-->>Controller: objetoEstudiante
 Controller->>Gestor: procesarEstudiante(objetoEstudiante)
 
 activate Gestor
 Gestor->>Evaluador: evaluarAlertaRoja(totalClases, inasistencias)
 activate Evaluador
 Evaluador-->>Gestor: boolean (true = Alerta Roja)
 deactivate Evaluador
 alt Requiere Generar Alerta
 Gestor->>Notificador: enviarNotificacion(nuevaAlerta)
 activate Notificador
 Notificador-->>Gestor: exitoNotificacion (true)
 deactivate Notificador
 end
 Gestor-->>Controller: listaAlertasGeneradas
 deactivate Gestor
 Controller-->>Docente: Respuesta HTTP 200 (OK + Alertas)
```

```mermaid
sequenceDiagram
 autonumber
 actor Docente as Docente / Sistema
 participant Controller as EstudianteController
 participant Gestor as GestorAlertas
 participant Evaluador as EvaluadorInasistencia
 participant Notificador as ServicioNotificacion
participant Repo as EstudianteRepository
 Docente->>Controller: registrarAsistencia(idEstudiante, fecha, esPresente)
 Controller->>Repo: buscarEstudiantePorId(idEstudiante)
 Repo-->>Controller: objetoEstudiante
 Controller->>Gestor: procesarEstudiante(objetoEstudiante)
 
 activate Gestor
 Gestor->>Evaluador: evaluarAlertaRoja(totalClases, inasistencias)
 activate Evaluador
 Evaluador-->>Gestor: boolean (true = Alerta Roja)
 deactivate Evaluador
 alt Requiere Generar Alerta
 Gestor->>Notificador: enviarNotificacion(nuevaAlerta)
 activate Notificador
 Notificador-->>Gestor: exitoNotificacion (true)
 deactivate Notificador
 end
 Gestor-->>Controller: listaAlertasGeneradas
 deactivate Gestor
 Controller-->>Docente: Respuesta HTTP 200 (OK + Alertas)
```

```mermaid
sequenceDiagram
 autonumber
 actor Docente as Docente / Sistema
 participant Controller as EstudianteController
 participant Gestor as GestorAlertas
 participant Evaluador as EvaluadorInasistencia
 participant Notificador as ServicioNotificacion
participant Repo as EstudianteRepository
 Docente->>Controller: registrarAsistencia(idEstudiante, fecha, esPresente)
 Controller->>Repo: buscarEstudiantePorId(idEstudiante)
 Repo-->>Controller: objetoEstudiante
 Controller->>Gestor: procesarEstudiante(objetoEstudiante)
 
 activate Gestor
 Gestor->>Evaluador: evaluarAlertaRoja(totalClases, inasistencias)
 activate Evaluador
 Evaluador-->>Gestor: boolean (true = Alerta Roja)
 deactivate Evaluador
 alt Requiere Generar Alerta
 Gestor->>Notificador: enviarNotificacion(nuevaAlerta)
 activate Notificador
 Notificador-->>Gestor: exitoNotificacion (true)
 deactivate Notificador
 end
 Gestor-->>Controller: listaAlertasGeneradas
 deactivate Gestor
 Controller-->>Docente: Respuesta HTTP 200 (OK + Alertas)


```mermaid
sequenceDiagram
    autonumber
    actor Rector as Rector
    participant Controller as RectorController
    participant Gestor as GestorEstudiantes
    participant Repo as EstudianteRepository
    participant Notificador as ServicioNotificacion

    Rector->>Controller: consultarEstudiante(idEstudiante)
    Controller->>Repo: buscarEstudiantePorId(idEstudiante)
    Repo-->>Controller: objetoEstudiante

    Controller->>Gestor: procesarInformacion(objetoEstudiante)
    activate Gestor
    Gestor->>Gestor: verificarEstadoAcademico()
    Gestor-->>Controller: informacionEstudiante
    deactivate Gestor

    Controller-->>Rector: mostrarInformacion(informacionEstudiante)

    Rector->>Controller: generarComunicado(idEstudiante, mensaje)
    Controller->>Notificador: enviarNotificacion(mensaje)
    activate Notificador
    Notificador-->>Controller: confirmacionEnvio
    deactivate Notificador

    Controller-->>Rector: Respuesta HTTP 200 (Comunicado enviado)
