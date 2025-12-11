package com.example.crud.service;

import com.example.crud.model.Articulo;
import com.example.crud.repository.repositoryArt;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class serviceArticuloImp implements serviceArticulo {
    private final repositoryArt articuloRepository;

    public serviceArticuloImp(repositoryArt articuloRepository) { // Constructor con inyección de dependencias
        this.articuloRepository = articuloRepository; // Asignamos el repositorio recibido al atributo interno
    }

   public List<Articulo> listarArticulos() {
        return articuloRepository.findAll();
    }

    @Override
    public Optional<Articulo> obtenerArticuloPorId(Long id) {
        return articuloRepository.findById(id);
    }

    @Override
    public Articulo guardarArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    @Override
    public Articulo actualizarArticulo(Long id, Articulo articulo) {
        articulo.setId(id);
        return articuloRepository.save(articulo);
    }

    @Override
    public void eliminarArticulo(Long id) {
        articuloRepository.deleteById(id);
    }

    @Override
    public List<Articulo> buscarPorNombre(String nombre) {
        return articuloRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Articulo> buscarPorPrecioMinimo(Double precioMinimo) {
        return articuloRepository.findByPrecioGreaterThanEqual(precioMinimo);
    }

    @Override
    public List<Articulo> buscarPorPrecioMaximo(Double precioMaximo) {
        return articuloRepository.findByPrecioLessThanEqual(precioMaximo);
    }

    @Override
    public List<Articulo> buscarPorPrecioEntre(Double precioMinimo, Double precioMaximo) {
        return articuloRepository.findByPrecioBetween(precioMinimo, precioMaximo);
    }

    @Override
    public List<Articulo> buscarPorNombreYPrecioEntre(String nombre, Double precioMinimo, Double precioMaximo) {
        return articuloRepository.findByNombreContainingIgnoreCaseAndPrecioBetween(nombre, precioMinimo, precioMaximo);
    }

    @Override
    public List<Articulo> listarPorCategoria(Long categoriaId) {
        return articuloRepository.findByCategoria_Id(categoriaId);
    }

}
