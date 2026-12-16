package com.andesrent.util;

/** Cálculos con la clase nativa Math. */
public class Calculadora {
    public static final double IGV = 0.18;

    private Calculadora() {}

    /** Redondea a 2 decimales usando Math.round. */
    public static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    /** Aplica un porcentaje de descuento (0.10 = 10%), nunca menor a 0. */
    public static double aplicarDescuento(double monto, double porcentaje) {
        return Math.max(0, redondear(monto - monto * porcentaje));
    }

    public static double conIGV(double monto) {
        return redondear(monto * (1 + IGV));
    }

    /** Días mínimos 1: Math.max evita alquileres de 0 días. */
    public static int diasValidos(int dias) {
        return Math.max(1, dias);
    }
}
