package com.andesrent.model;

public class Empleado extends Persona {
    private final String cargo;

    public Empleado(String dni, String nombre, String correo, String cargo) {
        super(dni, nombre, correo);
        this.cargo = cargo;
    }

    public String getCargo() { return cargo; }

    @Override
    public String getRol() { return "Empleado (" + cargo + ")"; }
}
