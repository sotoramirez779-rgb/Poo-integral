package com.andesrent.model;

/** Cliente con 3 o más alquileres: 10% de descuento (sobrescritura). */
public class ClienteFrecuente extends Cliente {
    public ClienteFrecuente(Cliente base) {
        super(base.getDni(), base.getNombre(), base.getCorreo(), base.getAlquileresRealizados());
    }

    @Override
    public double getDescuento() { return 0.10; }

    @Override
    public String getRol() { return "Cliente Frecuente"; }
}
