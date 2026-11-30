package es.iesteis.catalogo.entrega;

import java.math.BigDecimal;

interface ReglaEntrega {
    BigDecimal coste(int unidades);
}
