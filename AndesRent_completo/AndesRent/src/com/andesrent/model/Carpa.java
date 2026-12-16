package com.andesrent.model;

public class Carpa extends Equipo {
    private final int capacidad;

    public Carpa(String id, String nombre, double tarifa, int capacidad) {
        super(id, nombre, tarifa);
        this.capacidad = capacidad;
    }

    public int getCapacidad() { return capacidad; }

    /** Recargo de 10% por cada persona adicional sobre 2. */
    @Override
    public double calcularCosto(int dias) {
        int extra = Math.max(0, capacidad - 2);
        return getTarifaDiaria() * dias * (1 + 0.10 * extra);
    }

    @Override
    public String getCategoria() { return "Carpa"; }
}
