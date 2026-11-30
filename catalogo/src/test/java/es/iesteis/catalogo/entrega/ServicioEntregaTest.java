package es.iesteis.catalogo.entrega;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServicioEntregaTest {
    @Test
    void calculaElCosteDeDosUnidades() {
        var servicio = new ServicioEntrega(new Mensajeria());

        var coste = servicio.calcularCoste(2);

        assertEquals(new BigDecimal("5.00"), coste);
    }

    @Test
    void rechazaUnaCantidadQueNoEsPositiva() {
        var servicio = new ServicioEntrega(new RecogidaEnCentro());

        assertThrows(IllegalArgumentException.class, () -> servicio.calcularCoste(0));
    }
}
