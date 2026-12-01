# Arquitectura de despliegue – SATE-UNIAJC

## 1. Descripción

El modelo de despliegue representa los componentes tecnológicos necesarios para ejecutar SATE-UNIAJC y la manera en que se comunican entre sí.

La arquitectura contempla una interfaz web para los usuarios, un entorno de ejecución para la lógica del sistema, un repositorio de datos y un proceso de integración y despliegue automatizado.

## 2. Componentes

- **Cliente web:** permite a docentes, estudiantes y directivos acceder a las funcionalidades.
- **Interfaz gráfica:** desarrollada con HTML, CSS, JavaScript y Bootstrap.
- **Servidor de aplicación:** contiene los controladores y servicios encargados de procesar las solicitudes.
- **Base de datos:** almacena los registros de usuarios, estudiantes, asistencias, notas y alertas.
- **Entorno de integración:** utiliza GitHub Actions para ejecutar procesos automatizados de construcción y pruebas.

## 3. Diagrama de despliegue

```mermaid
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
```

## 4. Comunicación entre componentes

1. El usuario ingresa al sistema desde un navegador web.
2. La interfaz presenta las opciones disponibles según el perfil.
3. Las solicitudes se envían al servidor de aplicación mediante servicios web.
4. Los controladores reciben las peticiones y las dirigen a los servicios correspondientes.
5. Los servicios consultan o actualizan la información almacenada.
6. El motor de evaluación analiza los datos académicos y determina si corresponde generar una alerta.
7. El servidor devuelve los resultados a la interfaz.

## 5. Integración y despliegue

El repositorio GitHub sirve como punto central para almacenar el código y controlar sus versiones.

GitHub Actions se contempla como mecanismo de automatización para ejecutar la construcción del proyecto y las pruebas mediante un entorno Linux con JDK 17, Maven y JUnit 5.

El despliegue se dirige al ambiente de staging, de acuerdo con la configuración que se establezca para el proyecto.

## 6. Consideraciones técnicas

- La comunicación entre cliente y servidor debe realizarse mediante HTTPS.
- La conexión entre la aplicación y la base de datos se contempla mediante JDBC y SQL.
- La base de datos definitiva deberá seleccionarse entre las alternativas PostgreSQL y MySQL.
- El ambiente de staging permite validar el comportamiento del sistema antes de considerar una publicación definitiva.
