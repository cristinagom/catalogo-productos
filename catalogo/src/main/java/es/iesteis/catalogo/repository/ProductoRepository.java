package es.iesteis.catalogo.repository;

import es.iesteis.catalogo.model.Producto;
import java.util.Optional;

public interface ProductoRepository {
    Optional<Producto> buscarPorId(long id);
}
