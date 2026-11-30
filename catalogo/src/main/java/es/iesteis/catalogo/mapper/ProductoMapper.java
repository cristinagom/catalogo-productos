package es.iesteis.catalogo.mapper;

import es.iesteis.catalogo.dto.ProductoResumen;
import es.iesteis.catalogo.model.Producto;

public final class ProductoMapper {
    private ProductoMapper() {}

    public static ProductoResumen aResumen(Producto producto) {
        return new ProductoResumen(
            producto.id(), producto.nombre(), producto.existencias() > 0
        );
    }
}
