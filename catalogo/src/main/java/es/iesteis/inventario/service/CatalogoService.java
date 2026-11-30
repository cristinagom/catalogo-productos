package es.iesteis.inventario.service;

import java.util.List;
import java.util.Optional;
import es.iesteis.inventario.dto.ProductoEntrada;
import es.iesteis.inventario.dto.ProductoSalida;
import es.iesteis.inventario.mapper.ProductoMapper;
import es.iesteis.inventario.model.Producto;
import es.iesteis.inventario.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CatalogoService {
    private final ProductoRepository productos;

    public CatalogoService(ProductoRepository productos) {
        this.productos = productos;
    }

    public List<ProductoSalida> listar(String nombre) {
        return productos.findByNombreContainingIgnoreCaseOrderByNombreAsc(nombre.strip())
            .stream().map(ProductoMapper::aSalida).toList();
    }

    public Optional<ProductoSalida> buscar(Long id) {
        return productos.findById(id).map(ProductoMapper::aSalida);
    }

    @Transactional
    public ProductoSalida crear(ProductoEntrada entrada) {
        var producto = new Producto(entrada.nombre().strip(), entrada.marca().strip());
        return ProductoMapper.aSalida(productos.save(producto));
    }
}
