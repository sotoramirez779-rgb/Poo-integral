package com.andesrent;

import com.andesrent.model.*;
import com.andesrent.service.AlquilerService;
import com.andesrent.util.*;

/** Pruebas automáticas sin librerías externas. Ejecutar: java -cp out com.andesrent.Pruebas */
public class Pruebas {
    private static int ok = 0, fallos = 0;

    private static void verificar(String nombre, boolean condicion) {
        if (condicion) { ok++; System.out.println("  OK     " + nombre); }
        else { fallos++; System.out.println("  FALLÓ  " + nombre); }
    }

    private static boolean lanza(Runnable r) {
        try { r.run(); return false; } catch (RuntimeException e) { return true; }
    }

    public static void main(String[] args) {
        System.out.println("== Validador ==");
        verificar("DNI de 8 dígitos es válido", Validador.dniValido("12345678"));
        verificar("DNI corto es inválido", !Validador.dniValido("123"));
        verificar("DNI con letras es inválido", !Validador.dniValido("1234567a"));
        verificar("Correo válido", Validador.correoValido("ana@mail.com"));
        verificar("Correo sin arroba es inválido", !Validador.correoValido("anamail.com"));
        verificar("Correo terminado en punto es inválido", !Validador.correoValido("ana@mail."));
        verificar("Normaliza nombre", Validador.normalizarNombre("  juan   pÉREZ ").equals("Juan Pérez"));
        verificar("Enmascara DNI", Validador.enmascararDni("12345678").equals("12****78"));

        System.out.println("== Calculadora ==");
        verificar("Redondeo a 2 decimales", Calculadora.redondear(10.456) == 10.46);
        verificar("Días mínimos = 1", Calculadora.diasValidos(0) == 1 && Calculadora.diasValidos(-5) == 1);
        verificar("IGV 18%", Calculadora.conIGV(100) == 118.0);
        verificar("Descuento 10%", Calculadora.aplicarDescuento(100, 0.10) == 90.0);

        System.out.println("== Polimorfismo ==");
        verificar("Bicicleta 2 días = 58", new Bicicleta("X", "b", 25).calcularCosto(2) == 58.0);
        verificar("Carpa 4P, 1 día = 20 * 1.2 = 24", Math.abs(new Carpa("X", "c", 20, 4).calcularCosto(1) - 24.0) < 0.001);
        verificar("Carpa 2P sin recargo", new Carpa("X", "c", 12, 2).calcularCosto(1) == 12.0);
        verificar("Kayak 2 días sin descuento", new Kayak("X", "k", 40).calcularCosto(2) == 80.0);
        verificar("Kayak 4 días con 15% off", Math.abs(new Kayak("X", "k", 40).calcularCosto(4) - 136.0) < 0.001);
        verificar("Cliente 0% / Frecuente 10%",
                new Cliente("1", "a", "a@a.com").getDescuento() == 0.0
                        && new ClienteFrecuente(new Cliente("1", "a", "a@a.com")).getDescuento() == 0.10);

        System.out.println("== Servicio ==");
        AlquilerService s = new AlquilerService();
        s.registrarCliente("12345678", "ana lópez", "ana@mail.com");
        verificar("Cliente duplicado lanza error", lanza(() -> s.registrarCliente("12345678", "x", "x@x.com")));
        verificar("DNI inválido lanza error", lanza(() -> s.registrarCliente("1", "x", "x@x.com")));
        Alquiler a = s.alquilar("12345678", "K01", 4);
        verificar("Total kayak 4 días con IGV = 160.48", a.getTotal() == 160.48);
        verificar("Equipo queda no disponible", lanza(() -> s.alquilar("12345678", "K01", 1)));
        s.devolver(a.getId());
        verificar("Tras devolver se puede volver a alquilar", !lanza(() -> s.alquilar("12345678", "K01", 1)));
        verificar("Cliente inexistente lanza error", lanza(() -> s.alquilar("99999999", "B01", 1)));
        verificar("Equipo inexistente lanza error", lanza(() -> s.alquilar("12345678", "ZZZ", 1)));
        verificar("Devolver dos veces lanza error", lanza(() -> { s.devolver(a.getId()); }));

        s.alquilar("12345678", "B01", 1);   // 3er alquiler del cliente
        boolean frecuente = s.listarClientes().stream().anyMatch(c -> c instanceof ClienteFrecuente);
        verificar("Tras 3 alquileres es ClienteFrecuente", frecuente);
        verificar("Búsqueda 'carpa' encuentra 2", s.buscarEquipos("carpa").size() == 2);
        verificar("Orden por precio ascendente",
                s.equiposPorPrecio().get(0).getTarifaDiaria() <= s.equiposPorPrecio().get(1).getTarifaDiaria());

        System.out.printf("%nResultado: %d correctas, %d fallidas%n", ok, fallos);
        if (fallos > 0) System.exit(1);
    }
}
