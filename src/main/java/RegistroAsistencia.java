package com.masterminds.sate;

import java.time.LocalDate;

public class RegistroAsistencia {
    private final LocalDate fecha;
    private final boolean presente;

    public RegistroAsistencia(LocalDate fecha, boolean presente) {
        if (fecha == null) throw new IllegalArgumentException("La fecha es obligatoria.");
        this.fecha = fecha;
        this.presente = presente;
    }

    public LocalDate getFecha() { return fecha; }
    public boolean isPresente() { return presente; }
}
