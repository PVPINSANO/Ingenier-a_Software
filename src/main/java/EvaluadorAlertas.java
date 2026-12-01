package com.masterminds.sate;

public class EvaluadorAlertas {
    public Alerta evaluar(Estudiante estudiante) {
        if (estudiante == null) throw new IllegalArgumentException("El estudiante no puede ser nulo.");

        double inasistencia = estudiante.calcularPorcentajeInasistencia();
        double promedio = estudiante.calcularPromedio();

        // La alerta roja tiene prioridad sobre la amarilla.
        if (inasistencia > 15.0) {
            return new Alerta(TipoAlerta.ROJA,
                    String.format("Inasistencia de %.2f%%, superior al 15%%.", inasistencia));
        }

        if (promedio >= 3.0 && promedio <= 3.4) {
            return new Alerta(TipoAlerta.AMARILLA,
                    String.format("Promedio académico de %.2f, dentro del rango de 3.0 a 3.4.", promedio));
        }

        return new Alerta(TipoAlerta.SIN_ALERTA, "No cumple las condiciones de alerta definidas.");
    }
}
