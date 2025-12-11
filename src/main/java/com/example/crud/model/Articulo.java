package com.example.crud.model;
import jakarta.persistence.*;

@Entity
@Table(name = "articulo")
public class Articulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name= "nombre", nullable= false, length = 200)
    private String nombre;
    @Column(name = "precio", nullable = false)
    private Double precio;
    @Column(name = "imagen", nullable = true, length = 500)
    private String imagen;
    @ManyToOne
    @JoinColumn(name = "categoria")
    private  Categoria categoria;
    public Articulo(){}
    public Articulo(Long id, String nombre, Double precio, String imagen, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.categoria = categoria;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

}
