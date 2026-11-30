package es.iesteis.inventario.controller;

import es.iesteis.inventario.dto.ProductoSalida;
import es.iesteis.inventario.service.CatalogoService;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ProductoGraphqlController {
    private final CatalogoService catalogo;

    public ProductoGraphqlController(CatalogoService catalogo) {
        this.catalogo = catalogo;
    }

    @QueryMapping
    public List<ProductoSalida> productos(@Argument String nombre) {
        return catalogo.listar(nombre == null ? "" : nombre);
    }
}
