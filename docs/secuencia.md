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
    actor Rector as Rector
    participant Controller as EstudianteController
    participant Gestor as GestorAlertas
    participant Evaluador as EvaluadorInasistencia
    participant Notif as ServicioNotificacion
    participant Repo as EstudianteRepositorio

    Rector->>+Controller: consultarAlertasCriticas(periodo, grado)
    Controller->>+Repo: obtenerEstudiantesConAlerta(periodo, grado)
    Repo-->>-Controller: listaEstudiantesRiesgo
    Controller->>+Gestor: gestionarSeguimientoRector(listaEstudiantesRiesgo)
    Gestor->>+Evaluador: verificarEstadisticasDesercion(listaEstudiantesRiesgo)
    Evaluador-->>-Gestor: resumenMetricasRiesgo
    
    alt [Requiere Intervención Directa]
        Gestor->>+Notif: enviarCitacionAcudiente(idEstudiante, motivo)
        Notif-->>-Gestor: exitoNotificacion (true)
    end
    
    Gestor-->>-Controller: reporteConsolidadoRector
    Controller-->>-Rector: Respuesta HTTP 200 (OK + Reporte y Alertas)
```

```mermaid
sequenceDiagram
    autonumber
    actor Estudiante as Estudiante
    participant Controller as EstudianteController
    participant Gestor as GestorAlertas
    participant Evaluador as EvaluadorInasistencia
    participant Notif as ServicioNotificacion
    participant Repo as EstudianteRepositorio

    Estudiante->>+Controller: consultarMiAsistencia(idEstudiante)
    Controller->>+Repo: buscarEstudiantePorId(idEstudiante)
    Repo-->>-Controller: objetoEstudiante
    Controller->>+Gestor: verificarEstadoEstudiante(objetoEstudiante)
    Gestor->>+Evaluador: calcularPorcentajeAsistencia(totalClases, inasistencias)
    Evaluador-->>-Gestor: resumenAsistenciaYAlertas
    
    alt [Tiene Alerta Activa y Envía Justificación]
        Gestor->>+Notif: notificarJustificacionDocente(idEstudiante, soporte)
        Notif-->>-Gestor: exitoNotificacion (true)
    end
    
    Gestor-->>-Controller: estadoAsistenciaActualizado
    Controller-->>-Estudiante: Respuesta HTTP 200 (OK + Historial y Alertas)

 deactivate Gestor
 Controller-->>Docente: Respuesta HTTP 200 (OK + Alertas)

```
