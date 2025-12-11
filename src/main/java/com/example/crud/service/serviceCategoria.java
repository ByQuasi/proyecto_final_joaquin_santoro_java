package com.example.crud.service;

import com.example.crud.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface serviceCategoria {
    List<Categoria> listarCategorias();

    Optional<Categoria> obtenerCategoriaPorId(Long id);

    Categoria guardarCategoria(Categoria categoria);

    Categoria actualizarCategoria(Long id, Categoria categoria);

    void eliminarCategoria(Long id);

}
