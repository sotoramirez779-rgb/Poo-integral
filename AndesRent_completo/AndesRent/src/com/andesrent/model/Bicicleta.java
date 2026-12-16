package com.andesrent.model;

public class Bicicleta extends Equipo {
    private static final double KIT_SEGURIDAD = 8.0; // casco + candado

    public Bicicleta(String id, String nombre, double tarifa) {
        super(id, nombre, tarifa);
    }

    @Override
    public double calcularCosto(int dias) { return getTarifaDiaria() * dias + KIT_SEGURIDAD; }

    @Override
    public String getCategoria() { return "Bicicleta"; }
}
