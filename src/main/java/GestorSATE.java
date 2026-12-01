package com.masterminds.sate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GestorSATE {
    private final Map<String, Estudiante> estudiantes = new LinkedHashMap<>();
    private final List<SolicitudTutoria> solicitudes = new ArrayList<>();
    private final EvaluadorAlertas evaluador = new EvaluadorAlertas();

    public void registrarEstudiante(Estudiante estudiante) {
        if (estudiante == null) throw new IllegalArgumentException("El estudiante no puede ser nulo.");
        if (estudiantes.containsKey(estudiante.getIdentificacion()))
            throw new IllegalArgumentException("Ya existe un estudiante con esa identificación.");
        estudiantes.put(estudiante.getIdentificacion(), estudiante);
    }

    public Estudiante buscarEstudiante(String identificacion) {
        return estudiantes.get(identificacion);
    }

    public List<Estudiante> listarEstudiantes() {
        return Collections.unmodifiableList(new ArrayList<>(estudiantes.values()));
    }

    public void registrarAsistencia(String identificacion, LocalDate fecha, boolean presente) {
        obtenerEstudiante(identificacion).registrarAsistencia(new RegistroAsistencia(fecha, presente));
    }

    public void registrarCalificacion(String identificacion, double nota) {
        obtenerEstudiante(identificacion).agregarCalificacion(nota);
    }

    public Alerta consultarAlerta(String identificacion) {
        return evaluador.evaluar(obtenerEstudiante(identificacion));
    }

    public void solicitarTutoria(String identificacion, String motivo) {
        obtenerEstudiante(identificacion);
        solicitudes.add(new SolicitudTutoria(identificacion, motivo));
    }

    public List<SolicitudTutoria> listarSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }

    private Estudiante obtenerEstudiante(String identificacion) {
        Estudiante estudiante = estudiantes.get(identificacion);
        if (estudiante == null) throw new IllegalArgumentException("No existe un estudiante con esa identificación.");
        return estudiante;
    }
}
