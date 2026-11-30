package es.iesteis.inventario.repository;

import es.iesteis.inventario.model.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.TestConstructor;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class ProductoRepositoryTest {
    private final ProductoRepository productos;

    ProductoRepositoryTest(ProductoRepository productos) {
        this.productos = productos;
    }

    @Test
    void filtraPorNombreSinDistinguirMayusculas() {
        productos.saveAndFlush(new Producto("Cuaderno A5", "Papel Norte"));
        productos.saveAndFlush(new Producto("Bolígrafo azul", "Trazo Sur"));

        var resultado = productos.findByNombreContainingIgnoreCaseOrderByNombreAsc("CUADERNO");

        assertThat(resultado).extracting(Producto::getNombre)
            .containsExactly("Cuaderno A5");
    }
}
