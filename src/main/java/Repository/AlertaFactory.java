
package com.masterminds.sate.factory;

import com.masterminds.sate.Alerta;
import com.masterminds.sate.AlertaAmarilla;
import com.masterminds.sate.AlertaRoja;
import com.masterminds.sate.Estudiante;
import com.masterminds.sate.TipoAlerta;

public class AlertaFactory {

    public static Alerta crearAlerta(
            TipoAlerta tipo,
            Estudiante estudiante,
            String descripcion) {

        if (tipo == null) {
            throw new IllegalArgumentException(
                "El tipo de alerta no puede ser nulo."
            );
        }

        switch (tipo) {

            case AMARILLA:
                return new AlertaAmarilla(estudiante, descripcion);

            case ROJA:
                return new AlertaRoja(estudiante, descripcion);

            default:
                throw new IllegalArgumentException(
                    "Tipo de alerta no soportado: " + tipo
                );
        }
    }
}

