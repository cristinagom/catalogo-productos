package es.iesteis.catalogo.service;

import es.iesteis.catalogo.repository.ProductoRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductoServiceTest {
    @Test
    void informaCuandoElProductoNoExiste() {
        ProductoRepository vacio = id -> Optional.empty();
        var servicio = new ProductoService(vacio);

        assertThatThrownBy(() -> servicio.consultarStock(99L))
            .isInstanceOf(ProductoNoEncontradoException.class)
            .hasMessage("No existe el producto 99");
    }
}
