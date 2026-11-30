package es.iesteis.inventario.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("DIGITAL")
public class ProductoDigital extends MaterialCatalogo {
    private String formato;

    protected ProductoDigital() {}

    public ProductoDigital(Long id, String nombre, String formato) {
        super(id, nombre);
        this.formato = formato;
    }
}
