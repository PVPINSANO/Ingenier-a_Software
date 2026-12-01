package com.masterminds.sate;

public class Alerta {
    private final TipoAlerta tipo;
    private final String motivo;

    public Alerta(TipoAlerta tipo, String motivo) {
        this.tipo = tipo;
        this.motivo = motivo;
    }

    public TipoAlerta getTipo() { return tipo; }
    public String getMotivo() { return motivo; }

    @Override
    public String toString() {
        return tipo + " - " + motivo;
    }
}

