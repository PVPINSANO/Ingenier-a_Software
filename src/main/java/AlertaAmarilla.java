package com.masterminds.sate;

public class AlertaAmarilla extends Alerta {

    public AlertaAmarilla(Estudiante estudiante, String descripcion) {
        super(TipoAlerta.AMARILLA, descripcion);
    }
}
