package com.articulos.model;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.List;

// clase enum para representar las categorías de los artículos
public enum Categoria {
    ELECTRONICA("Electronica"),
    ROPA("Ropa"),
    HOGAR("Hogar"),
    JUGUETES("Juguetes"),
    DEPORTES("Deportes"),
    LIBROS("Libros"),
    BELLEZA("Belleza"),
    AUTOMOTRIZ("Automotriz");

    public final String nombre;

    Categoria(String nombre) {
        this.nombre = nombre;
    }

    @JsonCreator
    public static Categoria fromString(String nombre) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.nombre.equalsIgnoreCase(nombre)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Categoría no válida: " + nombre);
    }

    public List<String> getCategorias() {
        return List.of(ELECTRONICA.nombre, ROPA.nombre, HOGAR.nombre, JUGUETES.nombre, DEPORTES.nombre, LIBROS.nombre, BELLEZA.nombre, AUTOMOTRIZ.nombre);
    }

    public String getNombre() {
        return nombre;
    }
}
