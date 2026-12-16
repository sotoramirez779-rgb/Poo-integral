package com.andesrent.model;

public class Cliente extends Persona {
    private int alquileresRealizados;

    public Cliente(String dni, String nombre, String correo) {
        this(dni, nombre, correo, 0);
    }

    protected Cliente(String dni, String nombre, String correo, int alquileresRealizados) {
        super(dni, nombre, correo);
        this.alquileresRealizados = alquileresRealizados;
    }

    public int getAlquileresRealizados() { return alquileresRealizados; }
    public void sumarAlquiler() { alquileresRealizados++; }

    /** Descuento que recibe el cliente (0.0 a 1.0). Se sobrescribe en subclases. */
    public double getDescuento() { return 0.0; }

    @Override
    public String getRol() { return "Cliente"; }
}
