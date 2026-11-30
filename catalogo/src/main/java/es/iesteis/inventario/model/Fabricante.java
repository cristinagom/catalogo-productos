package es.iesteis.inventario.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fabricantes")
public class Fabricante {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @OneToMany(mappedBy = "fabricante")
    private List<ProductoRelacionado> productos = new ArrayList<>();

    protected Fabricante() {}

    public Fabricante(String nombre) {
        this.nombre = nombre;
    }

    public ProductoRelacionado incorporar(String nombre) {
        var producto = new ProductoRelacionado(nombre, this);
        productos.add(producto);
        return producto;
    }
}
