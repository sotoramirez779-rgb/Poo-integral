package com.andesrent.model;

public class Kayak extends Equipo {
    public Kayak(String id, String nombre, double tarifa) {
        super(id, nombre, tarifa);
    }

    /** 15% de descuento si se alquila 3 días o más. */
    @Override
    public double calcularCosto(int dias) {
        double base = getTarifaDiaria() * dias;
        return dias >= 3 ? base * 0.85 : base;
    }

    @Override
    public String getCategoria() { return "Kayak"; }
}
