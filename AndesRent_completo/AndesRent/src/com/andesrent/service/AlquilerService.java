package com.andesrent.service;

import com.andesrent.model.*;
import com.andesrent.repo.*;
import com.andesrent.util.*;

import java.util.*;

/** Reglas del negocio. Aquí vive la lógica; Main solo muestra menús. */
public class AlquilerService {
    private final Repositorio<Cliente> clientes = new RepositorioMemoria<>(Cliente::getDni);
    private final Repositorio<Equipo> equipos = new RepositorioMemoria<>(Equipo::getId);
    private final Repositorio<Empleado> empleados = new RepositorioMemoria<>(Empleado::getDni);
    private final Repositorio<Alquiler> alquileres = new RepositorioMemoria<>(Alquiler::getId);
    private int contador = 1;

    public AlquilerService() { cargarDatosIniciales(); }

    private void cargarDatosIniciales() {
        empleados.guardar(new Empleado("40111222", "Carlos Quispe", "carlos@andesrent.pe", "Recepcionista"));
        empleados.guardar(new Empleado("40333444", "Lucía Ramos", "lucia@andesrent.pe", "Guía"));
        equipos.guardar(new Bicicleta("B01", "Bici Montaña Trek", 25));
        equipos.guardar(new Bicicleta("B02", "Bici Ruta Giant", 30));
        equipos.guardar(new Carpa("C01", "Carpa Alpina 4P", 20, 4));
        equipos.guardar(new Carpa("C02", "Carpa Dome 2P", 12, 2));
        equipos.guardar(new Kayak("K01", "Kayak Río Doble", 40));
        equipos.guardar(new Kayak("K02", "Kayak Mar Simple", 28));
    }

    public void registrarCliente(String dni, String nombre, String correo) {
        if (!Validador.dniValido(dni)) throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        if (!Validador.textoValido(nombre)) throw new IllegalArgumentException("El nombre no puede estar vacío.");
        if (!Validador.correoValido(correo)) throw new IllegalArgumentException("Correo inválido.");
        if (clientes.buscarPorId(dni.trim()).isPresent()) throw new IllegalArgumentException("Ese DNI ya está registrado.");
        clientes.guardar(new Cliente(dni.trim(), Validador.normalizarNombre(nombre), correo.trim().toLowerCase()));
    }

    public Alquiler alquilar(String dni, String idEquipo, int dias) {
        return alquilar(dni, idEquipo, dias, "40111222");
    }

    public Alquiler alquilar(String dni, String idEquipo, int dias, String dniEmpleado) {
        Empleado empleado = empleados.buscarPorId(dniEmpleado.trim())
                .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado."));
        Cliente cliente = clientes.buscarPorId(dni.trim())
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado."));
        Equipo equipo = equipos.buscarPorId(idEquipo.trim().toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Equipo no encontrado."));
        if (!equipo.isDisponible()) throw new IllegalStateException("El equipo ya está alquilado.");

        dias = Calculadora.diasValidos(dias);
        double subtotal = equipo.calcularCosto(dias);                       // polimorfismo
        double conDescuento = Calculadora.aplicarDescuento(subtotal, cliente.getDescuento()); // polimorfismo
        double total = Calculadora.conIGV(conDescuento);

        Alquiler a = new Alquiler(String.format("A%03d", contador++), cliente, equipo, empleado, dias,
                Calculadora.redondear(subtotal), total);
        equipo.setDisponible(false);
        cliente.sumarAlquiler();
        subirNivelSiCorresponde(cliente);
        alquileres.guardar(a);
        return a;
    }

    /** A los 3 alquileres el cliente pasa a ser ClienteFrecuente. */
    private void subirNivelSiCorresponde(Cliente c) {
        if (c.getAlquileresRealizados() >= 3 && !(c instanceof ClienteFrecuente)) {
            clientes.guardar(new ClienteFrecuente(c));
        }
    }

    public void devolver(String idAlquiler) {
        Alquiler a = alquileres.buscarPorId(idAlquiler.trim().toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Alquiler no encontrado."));
        if (a.isDevuelto()) throw new IllegalStateException("Ese alquiler ya fue devuelto.");
        a.marcarDevuelto();
        a.getEquipo().setDisponible(true);
    }

    public List<Equipo> listarEquipos() { return equipos.listar(); }
    public List<Empleado> listarEmpleados() { return empleados.listar(); }
    public List<Cliente> listarClientes() { return clientes.listar(); }
    public List<Alquiler> listarAlquileres() { return alquileres.listar(); }

    public List<Equipo> buscarEquipos(String texto) {
        String t = texto.trim().toLowerCase();
        List<Equipo> res = new ArrayList<>();
        for (Equipo e : equipos.listar()) {
            if (e.getNombre().toLowerCase().contains(t) || e.getCategoria().toLowerCase().contains(t)) res.add(e);
        }
        return res;
    }

    public List<Equipo> equiposPorPrecio() {
        List<Equipo> lista = equipos.listar();
        lista.sort(Comparator.comparingDouble(Equipo::getTarifaDiaria));
        return lista;
    }

    public double ingresosTotales() {
        double suma = 0;
        for (Alquiler a : alquileres.listar()) suma += a.getTotal();
        return Calculadora.redondear(suma);
    }
}
