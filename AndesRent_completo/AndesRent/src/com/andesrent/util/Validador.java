package com.andesrent.util;

/** Validaciones y procesamiento con la clase String. */
public class Validador {
    private Validador() {}

    public static boolean dniValido(String dni) {
        return dni != null && dni.trim().matches("\\d{8}");
    }

    public static boolean correoValido(String correo) {
        if (correo == null) return false;
        String c = correo.trim().toLowerCase();
        int arroba = c.indexOf('@');
        return arroba > 0 && c.indexOf('.', arroba) > arroba + 1 && !c.endsWith(".");
    }

    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /** "juan  pérez" -> "Juan Pérez" */
    public static String normalizarNombre(String nombre) {
        String[] partes = nombre.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : partes) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(p.substring(0, 1).toUpperCase()).append(p.substring(1));
        }
        return sb.toString();
    }

    /** Oculta parte del DNI: 12345678 -> 12****78 */
    public static String enmascararDni(String dni) {
        return dni.substring(0, 2) + "****" + dni.substring(6);
    }
}
