
package com.masterminds.sate;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EvaluadorAlertasTest {

    private final EvaluadorAlertas evaluador = new EvaluadorAlertas();

    @Test
    void debeGenerarAlertaAmarilla() {
        Estudiante estudiante = new Estudiante("1", "Ana", "Sistemas");
        estudiante.agregarCalificacion(3.2);

        assertEquals(TipoAlerta.AMARILLA,
                evaluador.evaluar(estudiante).getTipo());
    }

    @Test
    void debeGenerarAlertaRoja() {
        Estudiante estudiante = new Estudiante("2", "Luis", "Sistemas");

        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now(), false));
        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now().plusDays(1), true));
        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now().plusDays(2), true));
        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now().plusDays(3), true));

        assertEquals(TipoAlerta.ROJA,
                evaluador.evaluar(estudiante).getTipo());
    }

    @Test
    void debeDarPrioridadALaAlertaRoja() {
        Estudiante estudiante = new Estudiante("3", "Carlos", "Sistemas");
        estudiante.agregarCalificacion(3.2);

        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now(), false));
        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now().plusDays(1), true));
        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now().plusDays(2), true));
        estudiante.registrarAsistencia(
                new RegistroAsistencia(java.time.LocalDate.now().plusDays(3), true));

        assertEquals(TipoAlerta.ROJA,
                evaluador.evaluar(estudiante).getTipo());
    }
}

