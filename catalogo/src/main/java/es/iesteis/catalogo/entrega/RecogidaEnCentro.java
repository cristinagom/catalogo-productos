package es.iesteis.catalogo.entrega;

import java.math.BigDecimal;

class RecogidaEnCentro implements ReglaEntrega {
    public BigDecimal coste(int unidades) {
        return BigDecimal.ZERO;
    }
}
