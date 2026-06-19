package com.articulos.service;

import com.articulos.mapper.ArticuloMapper;
import com.articulos.model.Articulo;
import com.articulos.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository repository;

    @Autowired
    private ArticuloMapper mapper;

    public Optional<Articulo> getById(Long id) {
         var articulo = repository.findById(id);
         return articulo.map(mapper::toModel);
    }

    public Articulo save(Articulo articulo) {
        var dto = repository.save(mapper.toDTO(articulo));
        return mapper.toModel(dto);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Artículo no encontrado con id: " + id);
        }
        repository.deleteById(id);
    }

    public Optional<Articulo> update(Long id, Articulo articulo) {
        if (repository.existsById(id)) {
            var existingArticulo = repository.getReferenceById(id);

            if(articulo.precio() <= 0){
                throw new RuntimeException("El precio debe ser mayor a 0");
            }

            if (articulo.stock() < 0) {
                throw new RuntimeException("El stock no puede ser negativo");
            }

            existingArticulo.setCategoria(articulo.categoria());
            var updatedArticulo = repository.save(existingArticulo);
            return Optional.of(mapper.toModel(updatedArticulo));
        } else {
            throw new RuntimeException("Artículo no encontrado con id: " + articulo.id());
        }
    }

    public List<Articulo> getAll() {
        var dtos = repository.findAll();
        return dtos.stream().map(mapper::toModel).toList();
    }

    public Optional<List<Articulo>> getAllByName(String name) {
        var articulos = repository.findAllByName(name);
        //Optional.ofNullable se utiliza para crear un Optional a partir de un valor que puede ser nulo.
        // Si el valor es nulo, se crea un Optional vacío; de lo contrario, se crea un Optional que contiene el valor.
        return Optional.ofNullable(articulos).map(list -> list.stream().map(mapper::toModel).toList());
    }

    public Optional<Articulo> getByNameSingle(String name) {
        var articulo = repository.findByName(name);
        return Optional.ofNullable(articulo).map(mapper::toModel);
    }

}
