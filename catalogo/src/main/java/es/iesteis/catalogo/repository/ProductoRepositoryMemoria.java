package es.iesteis.catalogo.repository;

import es.iesteis.catalogo.model.Producto;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ProductoRepositoryMemoria implements ProductoRepository {
    private final Map<Long, Producto> productos =
        Map.of(1L, new Producto(1L, "Cuaderno", 3));

    @Override
    public Optional<Producto> buscarPorId(long id) {
        return Optional.ofNullable(productos.get(id));
    }
}
