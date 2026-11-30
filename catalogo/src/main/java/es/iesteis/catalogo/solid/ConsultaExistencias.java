package es.iesteis.catalogo.solid;

import es.iesteis.catalogo.model.Producto;
import java.util.Optional;

class ConsultaExistencias {
    private final ConsultaCatalogo catalogo;

    ConsultaExistencias(ConsultaCatalogo catalogo) {
        this.catalogo = catalogo;
    }

    int unidades(long id) {
        return catalogo.buscarPorId(id).map(Producto::existencias).orElse(0);
    }
}
