package es.iesteis.catalogo.entrega;

import java.math.BigDecimal;

class Mensajeria implements ReglaEntrega {
    public BigDecimal coste(int unidades) {
        return new BigDecimal("2.50").multiply(BigDecimal.valueOf(unidades));
    }
}
