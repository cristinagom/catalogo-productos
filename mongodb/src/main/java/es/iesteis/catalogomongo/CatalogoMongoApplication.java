package es.iesteis.catalogomongo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CatalogoMongoApplication {
    public static void main(String[] args) {
        try (var contexto = SpringApplication.run(CatalogoMongoApplication.class, args)) {
            // El comando ya se ha ejecutado cuando SpringApplication.run devuelve el contexto.
        }
    }
}
