package es.iesteis.catalogo.solid;

import es.iesteis.catalogo.model.Producto;
import java.util.Optional;

interface ConsultaCatalogo {
    Optional<Producto> buscarPorId(long id);
}
