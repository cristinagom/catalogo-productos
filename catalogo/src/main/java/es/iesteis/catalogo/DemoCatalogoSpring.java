package es.iesteis.catalogo;

import es.iesteis.catalogo.controller.ProductoController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoCatalogoSpring {
    public static void main(String[] args) {
        try (var contexto = new AnnotationConfigApplicationContext(
                "es.iesteis.catalogo.controller",
                "es.iesteis.catalogo.service",
                "es.iesteis.catalogo.repository")) {
            var controlador = contexto.getBean(ProductoController.class);
            System.out.println(controlador.mostrarStock(1L));
        }
    }
}
