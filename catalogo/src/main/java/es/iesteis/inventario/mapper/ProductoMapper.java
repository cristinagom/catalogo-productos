package es.iesteis.inventario.mapper;

import es.iesteis.inventario.dto.ProductoSalida;
import es.iesteis.inventario.model.Producto;

public final class ProductoMapper {
    private ProductoMapper() {}

    public static ProductoSalida aSalida(Producto producto) {
        return new ProductoSalida(producto.getId(), producto.getNombre(), producto.getMarca());
    }
}
