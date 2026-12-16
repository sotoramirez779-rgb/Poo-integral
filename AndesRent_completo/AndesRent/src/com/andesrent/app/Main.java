package com.andesrent.app;

import com.andesrent.model.*;
import com.andesrent.service.AlquilerService;
import com.andesrent.util.Validador;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final AlquilerService servicio = new AlquilerService();

    public static void main(String[] args) {
        int opcion = -1;
        do {
            System.out.println("\n===== ANDESRENT - Alquiler de equipos de aventura =====");
            System.out.println("1. Ver equipos      2. Buscar equipo     3. Equipos por precio");
            System.out.println("4. Registrar cliente 5. Ver clientes     6. Alquilar");
            System.out.println("7. Devolver         8. Ver alquileres    9. Ingresos totales");
            System.out.println("10. Ver empleados   0. Salir");
            try {
                opcion = leerEntero("Opción: ");
                switch (opcion) {
                    case 1 -> mostrar(servicio.listarEquipos());
                    case 2 -> mostrar(servicio.buscarEquipos(leer("Texto a buscar: ")));
                    case 3 -> mostrar(servicio.equiposPorPrecio());
                    case 4 -> {
                        servicio.registrarCliente(leer("DNI: "), leer("Nombre: "), leer("Correo: "));
                        System.out.println("Cliente registrado.");
                    }
                    case 5 -> {
                        for (Cliente c : servicio.listarClientes()) {
                            System.out.println(c + " | DNI visible: " + Validador.enmascararDni(c.getDni())
                                    + " | alquileres: " + c.getAlquileresRealizados());
                        }
                    }
                    case 6 -> {
                        mostrar(servicio.listarEmpleados());
                        System.out.println("Registrado: " + servicio.alquilar(leer("DNI cliente: "),
                                leer("ID equipo: "), leerEntero("Días: "), leer("DNI del empleado que atiende: ")));
                    }
                    case 7 -> { servicio.devolver(leer("ID alquiler: ")); System.out.println("Devolución registrada."); }
                    case 8 -> mostrar(servicio.listarAlquileres());
                    case 9 -> System.out.printf("Ingresos totales: S/ %.2f%n", servicio.ingresosTotales());
                    case 10 -> mostrar(servicio.listarEmpleados());
                    case 0 -> System.out.println("¡Hasta pronto!");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("⚠ " + e.getMessage());
            } catch (NoSuchElementException e) {   // entrada cerrada (Ctrl+D / Ctrl+Z)
                System.out.println("\nEntrada finalizada. Cerrando el programa.");
                opcion = 0;
            }
        } while (opcion != 0);
    }

    private static <T> void mostrar(List<T> lista) {
        if (lista.isEmpty()) { System.out.println("(sin resultados)"); return; }
        for (T t : lista) System.out.println(t);
    }

    private static String leer(String msg) { System.out.print(msg); return in.nextLine(); }

    private static int leerEntero(String msg) {
        while (true) {
            try { return Integer.parseInt(leer(msg).trim()); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número válido."); }
        }
    }
}
