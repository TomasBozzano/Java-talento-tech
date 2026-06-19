package com.articulos.dto;

import com.articulos.model.Categoria;
import jakarta.persistence.*;
import lombok.*;

@Entity(name = "Articulo")
@Table(name = "articulos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class ArticuloDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    private Double precio;

    private Integer stock;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    public static ArticuloDTO fromModel(ArticuloDTO articulo) {
        return new ArticuloDTO(
                articulo.getId(),
                articulo.getNombre(),
                articulo.getDescripcion(),
                articulo.getPrecio(),
                articulo.getStock(),
                articulo.getCategoria()
        );
    }

    public static ArticuloDTO toModel(ArticuloDTO dto) {
        return new ArticuloDTO(
                dto.getId(),
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getCategoria()
        );
    }


}
