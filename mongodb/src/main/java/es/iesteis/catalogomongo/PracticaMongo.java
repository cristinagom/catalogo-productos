package es.iesteis.catalogomongo;

import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class PracticaMongo implements ApplicationRunner {
    private final ProductoDocumentoRepository productos;

    public PracticaMongo(ProductoDocumentoRepository productos) {
        this.productos = productos;
    }

    @Override
    public void run(ApplicationArguments argumentos) {
        var opciones = argumentos.getNonOptionArgs();
        if (opciones.isEmpty()) {
            System.out.println("Comandos: ejemplo | listar ETIQUETA | crear NOMBRE MARCA [ETIQUETA...]");
            return;
        }
        switch (opciones.getFirst()) {
            case "ejemplo" -> {
                exigirArgumentos(opciones.size() == 1, "ejemplo");
                var muestra = new ProductoDocumento("cuaderno-a5", "Cuaderno A5",
                    "Papel Norte", List.of("papeleria", "oficina"));
                System.out.println(productos.save(muestra));
                listar("papeleria");
            }
            case "listar" -> {
                exigirArgumentos(opciones.size() == 2, "listar ETIQUETA");
                listar(opciones.get(1));
            }
            case "crear" -> {
                exigirArgumentos(opciones.size() >= 3, "crear NOMBRE MARCA [ETIQUETA...]");
                var producto = new ProductoDocumento(null, opciones.get(1), opciones.get(2),
                    List.copyOf(opciones.subList(3, opciones.size())));
                System.out.println(productos.save(producto));
            }
            default -> throw new IllegalArgumentException("Comando desconocido: " + opciones.getFirst());
        }
    }

    private void listar(String etiqueta) {
        productos.findByEtiquetasContaining(etiqueta).forEach(System.out::println);
    }

    private static void exigirArgumentos(boolean validos, String uso) {
        if (!validos) {
            throw new IllegalArgumentException("Uso: " + uso);
        }
    }
}
