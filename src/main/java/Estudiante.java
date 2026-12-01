package com.masterminds.sate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estudiante {
    private final String identificacion;
    private final String nombre;
    private final String programa;
    private final List<RegistroAsistencia> asistencias = new ArrayList<>();
    private final List<Double> calificaciones = new ArrayList<>();

    public Estudiante(String identificacion, String nombre, String programa) {
        if (identificacion == null || identificacion.isBlank()) throw new IllegalArgumentException("La identificación es obligatoria.");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        if (programa == null || programa.isBlank()) throw new IllegalArgumentException("El programa es obligatorio.");
        this.identificacion = identificacion.trim();
        this.nombre = nombre.trim();
        this.programa = programa.trim();
    }

    public void registrarAsistencia(RegistroAsistencia registro) {
        if (registro == null) throw new IllegalArgumentException("El registro no puede ser nulo.");
        asistencias.add(registro);
    }

    public void agregarCalificacion(double nota) {
        if (nota < 0 || nota > 5) throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0.");
        calificaciones.add(nota);
    }

    public double calcularPorcentajeInasistencia() {
        if (asistencias.isEmpty()) return 0.0;
        long ausencias = asistencias.stream().filter(a -> !a.isPresente()).count();
        return (ausencias * 100.0) / asistencias.size();
    }

    public double calcularPromedio() {
        if (calificaciones.isEmpty()) return 0.0;
        return calificaciones.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public String getIdentificacion() { return identificacion; }
    public String getNombre() { return nombre; }
    public String getPrograma() { return programa; }
    public List<RegistroAsistencia> getAsistencias() { return Collections.unmodifiableList(asistencias); }
    public List<Double> getCalificaciones() { return Collections.unmodifiableList(calificaciones); }
}
