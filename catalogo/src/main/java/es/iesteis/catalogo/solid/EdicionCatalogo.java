package es.iesteis.catalogo.solid;

import es.iesteis.catalogo.model.Producto;
import java.util.Optional;

interface EdicionCatalogo {
    void guardar(Producto producto);
}
