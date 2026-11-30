package es.iesteis.catalogomongo;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductoDocumentoRepository
        extends MongoRepository<ProductoDocumento, String> {
    List<ProductoDocumento> findByEtiquetasContaining(String etiqueta);
}
