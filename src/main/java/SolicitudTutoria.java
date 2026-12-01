package com.masterminds.sate;

import java.time.LocalDate;

public class SolicitudTutoria {
    private final String identificacionEstudiante;
    private final String motivo;
    private final LocalDate fechaSolicitud;

    public SolicitudTutoria(String identificacionEstudiante, String motivo) {
        if (identificacionEstudiante == null || identificacionEstudiante.isBlank())
            throw new IllegalArgumentException("La identificación del estudiante es obligatoria.");
        if (motivo == null || motivo.isBlank()) throw new IllegalArgumentException("El motivo es obligatorio.");
        this.identificacionEstudiante = identificacionEstudiante.trim();
        this.motivo = motivo.trim();
        this.fechaSolicitud = LocalDate.now();
    }

    public String getIdentificacionEstudiante() { return identificacionEstudiante; }
    public String getMotivo() { return motivo; }
    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
}
