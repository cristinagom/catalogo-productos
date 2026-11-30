package es.iesteis.catalogo;

import es.iesteis.catalogo.config.CatalogoConfig;
import es.iesteis.catalogo.controller.ProductoController;
import es.iesteis.catalogo.service.ProductoService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoCatalogoConBean {
    public static void main(String[] args) {
        try (var contexto = new AnnotationConfigApplicationContext(
                CatalogoConfig.class, ProductoService.class, ProductoController.class)) {
            var controlador = contexto.getBean(ProductoController.class);
            System.out.println(controlador.mostrarStock(1L));
        }
    }
}
