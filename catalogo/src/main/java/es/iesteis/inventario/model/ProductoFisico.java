package es.iesteis.inventario.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("FISICO")
public class ProductoFisico extends MaterialCatalogo {
    @Column(name = "peso_gramos")
    private Integer pesoGramos;

    protected ProductoFisico() {}

    public ProductoFisico(Long id, String nombre, int pesoGramos) {
        super(id, nombre);
        this.pesoGramos = pesoGramos;
    }
}
