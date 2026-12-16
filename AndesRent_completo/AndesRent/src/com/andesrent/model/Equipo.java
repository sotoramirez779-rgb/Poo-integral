package com.andesrent.model;

/** Clase abstracta: cualquier equipo de aventura que se alquila. */
public abstract class Equipo implements Tarifable {
    private final String id;
    private final String nombre;
    private final double tarifaDiaria;
    private boolean disponible = true;

    protected Equipo(String id, String nombre, double tarifaDiaria) {
        this.id = id;
        this.nombre = nombre;
        this.tarifaDiaria = tarifaDiaria;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getTarifaDiaria() { return tarifaDiaria; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public abstract String getCategoria();

    @Override
    public String toString() {
        return String.format("%-5s %-9s %-22s S/ %6.2f/día  %s",
                id, getCategoria(), nombre, tarifaDiaria,
                disponible ? "Disponible" : "Alquilado");
    }
}
