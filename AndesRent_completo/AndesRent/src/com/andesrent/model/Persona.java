package com.andesrent.model;

/** Clase abstracta base. Atributos privados (encapsulamiento). */
public abstract class Persona {
    private final String dni;
    private String nombre;
    private String correo;

    protected Persona(String dni, String nombre, String correo) {
        this.dni = dni;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCorreo(String correo) { this.correo = correo; }

    /** Cada tipo de persona declara su rol. */
    public abstract String getRol();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %s", getRol(), nombre, correo, dni);
    }
}
