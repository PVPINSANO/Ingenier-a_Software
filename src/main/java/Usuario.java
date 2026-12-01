package com.masterminds.sate;

public class Usuario {
    private final String nombre;
    private final String correo;
    private final Rol rol;

    public Usuario(String nombre, String correo, Rol rol) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        if (correo == null || correo.isBlank()) throw new IllegalArgumentException("El correo es obligatorio.");
        if (rol == null) throw new IllegalArgumentException("El rol es obligatorio.");
        this.nombre = nombre.trim();
        this.correo = correo.trim().toLowerCase();
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public Rol getRol() { return rol; }
}
