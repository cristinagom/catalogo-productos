package es.iesteis.inventario.model;

import jakarta.persistence.*;

@Entity
@Table(name = "material_catalogo")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo")
public abstract class MaterialCatalogo {
    @Id
    private Long id;

    private String nombre;

    protected MaterialCatalogo() {}

    protected MaterialCatalogo(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
}
