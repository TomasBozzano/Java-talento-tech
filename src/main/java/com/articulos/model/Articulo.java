package com.articulos.model;

import com.articulos.dto.ArticuloDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Optional;


// clase record es una clase inmutable que se utiliza para representar datos.
public record Articulo (
        @NotBlank Long id,
        @NotBlank String nombre,
        @NotBlank String descripcion,
        @NotNull Double precio,
        @NotNull Integer stock,
        @NotBlank Categoria categoria
) {
    public Articulo(ArticuloDTO dto) {
        this(dto.getId(),
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getCategoria());
    }
}
