package com.andesrent.repo;

import java.util.*;
import java.util.function.Function;

/** BD temporal: un mapa en memoria que conserva el orden de inserción. */
public class RepositorioMemoria<T> implements Repositorio<T> {
    private final Map<String, T> datos = new LinkedHashMap<>();
    private final Function<T, String> extraerId;

    public RepositorioMemoria(Function<T, String> extraerId) {
        this.extraerId = extraerId;
    }

    @Override public void guardar(T e) { datos.put(extraerId.apply(e), e); }
    @Override public Optional<T> buscarPorId(String id) { return Optional.ofNullable(datos.get(id)); }
    @Override public List<T> listar() { return new ArrayList<>(datos.values()); }
    @Override public boolean eliminar(String id) { return datos.remove(id) != null; }
}
