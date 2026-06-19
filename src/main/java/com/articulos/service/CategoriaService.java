package com.articulos.service;

import com.articulos.model.Categoria;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class CategoriaService {

    // Los valores de un enum se pueden obtener usando el metodo values()
    public List<String> getCategorias() {
        return Arrays.stream(Categoria.values())
                .map(Categoria::getNombre)
                .toList();
    }
}
