package com.articulos.repository;

import com.articulos.dto.ArticuloDTO;
import com.articulos.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticuloRepository extends JpaRepository<ArticuloDTO, Long> {

    List<ArticuloDTO> findAllByName(String name);
    ArticuloDTO findByName(String name);

}
