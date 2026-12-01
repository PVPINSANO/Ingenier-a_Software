# Diagrama de Despliegue - SATE-UNIAJC
Representación de la infraestructura física y entornos del sistema para el ambiente de Staging.
```mermaid
graph TD
   subgraph ClientNode [Nodo Cliente - Navegador Web o App Movil]
       UI[Interfaz de Usuario SATE - HTML5 y Bootstrap]
   end
   subgraph GitHubNode [Nodo CI-CD - GitHub Actions]
       Runner[Runner Linux - Maven, JDK 17 y JUnit 5]
   end
   subgraph AppServerNode [Nodo Servidor de Aplicacion - Staging Cloud]
       MVC[Controladores y Servicios - SATE Core Engine]
   end
   subgraph DBNode [Nodo Servidor de Base de Datos]
       DB[(PostgreSQL o MySQL Data Store)]
   end
   UI -->|HTTPS / REST API| MVC
   Runner -->|Automated Deployment / SSH| MVC
   MVC -->|JDBC / SQL Connection| DB
``` mermaid
flowchart TB
    subgraph USUARIO["Entorno del usuario"]
        A["Docente / Estudiante / Director"]
        B["Navegador web"]
        C["Interfaz SATE-UNIAJC<br/>HTML - CSS - JavaScript - Bootstrap"]
        A --> B
        B --> C
    end

    subgraph AUTOMATIZACION["Entorno de integración continua"]
        D["Repositorio GitHub"]
        E["GitHub Actions"]
        F["Runner Linux<br/>JDK 17 - Maven - JUnit 5"]
        D --> E
        E --> F
    end

    subgraph SERVIDOR["Entorno de aplicación - Staging"]
        G["Servidor de aplicación"]
        H["Controladores"]
        I["Servicios de gestión académica"]
        J["Motor de evaluación de alertas"]
        G --> H
        H --> I
        I --> J
    end

    subgraph DATOS["Entorno de persistencia"]
        K[("Base de datos<br/>PostgreSQL o MySQL")]
    end

    C -->|"HTTPS / REST"| G
    F -->|"Proceso de despliegue"| G
    I -->|"JDBC / SQL"| K
