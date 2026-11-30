package es.iesteis.catalogo;

import es.iesteis.catalogo.controller.ProductoController;
import es.iesteis.catalogo.repository.ProductoRepositoryMemoria;
import es.iesteis.catalogo.service.ProductoService;

public class DemoCatalogo {
    public static void main(String[] args) {
        var repositorio = new ProductoRepositoryMemoria();
        var servicio = new ProductoService(repositorio);
        var controlador = new ProductoController(servicio);

        System.out.println(controlador.mostrarStock(1L));
    }
}
