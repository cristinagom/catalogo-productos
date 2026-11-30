package es.iesteis.catalogo.config;

import es.iesteis.catalogo.repository.ProductoRepository;
import es.iesteis.catalogo.repository.ProductoRepositoryMemoria;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class CatalogoConfig {
    @Bean
    ProductoRepository productos() {
        return new ProductoRepositoryMemoria();
    }
}
