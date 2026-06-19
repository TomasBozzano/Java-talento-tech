package com.articulos.mapper;

import com.articulos.dto.ArticuloDTO;
import com.articulos.model.Articulo;
import org.springframework.stereotype.Component;

@Component
public class ArticuloMapper {

    public ArticuloDTO toDTO(Articulo articulo) {
        return new ArticuloDTO(
                articulo.id(),
                articulo.nombre(),
                articulo.descripcion(),
                articulo.precio(),
                articulo.stock(),
                articulo.categoria()
        );
    }

    public Articulo toModel(ArticuloDTO dto) {
        return new Articulo(
                dto.getId(),
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getCategoria()
        );
    }
}
