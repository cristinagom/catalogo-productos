package es.iesteis.catalogo.controller;

import es.iesteis.catalogo.service.ProductoService;
import org.springframework.stereotype.Controller;

@Controller
public class ProductoController {
    private final ProductoService servicio;

    public ProductoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    public String mostrarStock(long id) {
        return "Unidades disponibles: " + servicio.consultarStock(id);
    }
}
