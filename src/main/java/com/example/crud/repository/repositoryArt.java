package com.example.crud.repository;

import com.example.crud.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface repositoryArt extends JpaRepository<Articulo, Long> {
    List<Articulo> findByNombreContainingIgnoreCase(String nombre);

    List<Articulo> findByPrecioGreaterThanEqual(Double precioMinimo);

    List<Articulo> findByPrecioLessThanEqual(Double precioMaximo);

    List<Articulo> findByPrecioBetween(Double precioMinimo, Double precioMaximo);

    List<Articulo> findByImagenNotNull(String imagen);
    List<Articulo> findByNombreContainingIgnoreCaseAndPrecioBetween(
            String nombre,
            Double precioMinimo,
            Double precioMaximo
    );
    List<Articulo> findByCategoria_Id(Long categoriaId);
}
