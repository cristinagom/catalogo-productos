package es.iesteis.inventario.controller;

import es.iesteis.inventario.config.SeguridadConfig;
import es.iesteis.inventario.service.CatalogoService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoApi.class)
@Import(SeguridadConfig.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class ProductoApiTest {
    private final MockMvc mvc;

    @MockitoBean
    private CatalogoService catalogo;

    ProductoApiTest(MockMvc mvc) {
        this.mvc = mvc;
    }

    @Test
    void rechazaElNombreVacioAntesDeLlamarAlServicio() throws Exception {
        mvc.perform(post("/api/productos")
            .contentType("application/json")
            .content("""
                {"nombre":"","marca":"Papel Norte"}
                """))
            .andExpect(status().isBadRequest());
        verifyNoInteractions(catalogo);
    }
}
