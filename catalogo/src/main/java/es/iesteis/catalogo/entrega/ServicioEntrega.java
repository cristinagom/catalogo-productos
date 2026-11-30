package es.iesteis.catalogo.entrega;

import java.math.BigDecimal;

class ServicioEntrega {
    private final ReglaEntrega regla;

    ServicioEntrega(ReglaEntrega regla) {
        this.regla = regla;
    }

    BigDecimal calcularCoste(int unidades) {
        if (unidades < 1) {
            throw new IllegalArgumentException("Debe haber al menos una unidad");
        }
        return regla.coste(unidades);
    }
}
