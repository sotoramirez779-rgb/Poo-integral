package com.andesrent.repo;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de acceso a datos. Hoy lo cumple una "BD temporal" en memoria;
 * mañana se puede crear una versión JDBC sin tocar el resto del sistema.
 */
public interface Repositorio<T> {
    void guardar(T elemento);
    Optional<T> buscarPorId(String id);
    List<T> listar();
    boolean eliminar(String id);
}
