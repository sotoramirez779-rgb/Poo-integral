package com.andesrent.model;

import java.time.LocalDate;

public class Alquiler {
    private final String id;
    private final Cliente cliente;
    private final Equipo equipo;
    private final Empleado atendidoPor;
    private final int dias;
    private final double subtotal;
    private final double total;
    private final LocalDate fecha = LocalDate.now();
    private boolean devuelto;

    public Alquiler(String id, Cliente cliente, Equipo equipo, Empleado atendidoPor, int dias, double subtotal, double total) {
        this.id = id; this.cliente = cliente; this.equipo = equipo; this.atendidoPor = atendidoPor;
        this.dias = dias; this.subtotal = subtotal; this.total = total;
    }

    public String getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Equipo getEquipo() { return equipo; }
    public Empleado getAtendidoPor() { return atendidoPor; }
    public int getDias() { return dias; }
    public double getSubtotal() { return subtotal; }
    public double getTotal() { return total; }
    public boolean isDevuelto() { return devuelto; }
    public void marcarDevuelto() { this.devuelto = true; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %d día(s) | Total (con IGV): S/ %.2f | %s | Atendió: %s | %s",
                id, cliente.getNombre(), equipo.getNombre(), dias, total, fecha, atendidoPor.getNombre(),
                devuelto ? "Devuelto" : "En curso");
    }
}
