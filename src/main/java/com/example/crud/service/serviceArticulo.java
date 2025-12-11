package com.example.crud.service;
import com.example.crud.model.Articulo;
import java.util.List;
import java.util.Optional;

public interface serviceArticulo {
    List<Articulo> listarArticulos();

    Optional<Articulo> obtenerArticuloPorId(Long id);

    Articulo guardarArticulo(Articulo articulo);

    Articulo actualizarArticulo(Long id, Articulo articulo);

    void eliminarArticulo(Long id);

    List<Articulo> buscarPorNombre(String nombre);

    List<Articulo> buscarPorPrecioMinimo(Double precioMinimo);

    List<Articulo> buscarPorPrecioMaximo(Double precioMaximo);

    List<Articulo> buscarPorPrecioEntre(Double precioMinimo, Double precioMaximo);

    List<Articulo> buscarPorNombreYPrecioEntre(String nombre, Double precioMinimo, Double precioMaximo);

    List<Articulo> listarPorCategoria(Long categoriaId);

}
