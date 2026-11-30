package es.iesteis.catalogo.service;

import es.iesteis.catalogo.model.Producto;
import es.iesteis.catalogo.repository.ProductoRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {
    private final ProductoRepository repositorio;

    public ProductoService(ProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public int consultarStock(long id) {
        return repositorio.buscarPorId(id)
            .map(Producto::existencias)
            .orElseThrow(() -> new ProductoNoEncontradoException(id));
    }
}
