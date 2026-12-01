package com.masterminds.sate;

public class AlertaRoja extends Alerta {

    public AlertaRoja(Estudiante estudiante, String descripcion) {
        super(TipoAlerta.ROJA, descripcion);
    }
}
