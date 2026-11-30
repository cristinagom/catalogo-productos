package es.iesteis.inventario.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "CATALOGO_EDITOR_PASSWORD=clave-de-pruebas")
@AutoConfigureMockMvc
@ActiveProfiles("seguridad")
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class SeguridadTest {
    private static final String PRODUCTO = """
        {"nombre":"Libreta","marca":"Papel Norte"}
        """;

    private final MockMvc mvc;

    SeguridadTest(MockMvc mvc) {
        this.mvc = mvc;
    }

    @Test
    void permiteConsultarSinCuenta() throws Exception {
        mvc.perform(get("/api/productos")).andExpect(status().isOk());
    }

    @Test
    void exigeElRolEditorYUnTokenCsrfParaCrear() throws Exception {
        mvc.perform(post("/api/productos").with(user("lector").roles("LECTOR")).with(csrf())
            .contentType(MediaType.APPLICATION_JSON).content(PRODUCTO))
            .andExpect(status().isForbidden());

        mvc.perform(post("/api/productos").with(user("editor").roles("EDITOR"))
            .contentType(MediaType.APPLICATION_JSON).content(PRODUCTO))
            .andExpect(status().isForbidden());

        mvc.perform(post("/api/productos").with(user("editor").roles("EDITOR")).with(csrf())
            .contentType(MediaType.APPLICATION_JSON).content(PRODUCTO))
            .andExpect(status().isCreated());
    }
}
