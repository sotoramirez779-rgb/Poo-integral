package com.andesrent.model;

/** Interfaz: todo lo que puede cobrarse por días. */
public interface Tarifable {
    double calcularCosto(int dias);
}
