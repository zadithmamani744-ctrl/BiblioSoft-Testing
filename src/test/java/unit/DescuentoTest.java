package unit;

import app.Descuento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Sesiones 2 y 3: caminos independientes y límites de la regla de descuento. */
class DescuentoTest {
    private Descuento descuento;

    @BeforeEach
    void preparar() {
        descuento = new Descuento();
    }

    @Test
    void caminoA_montoCero() {
        assertEquals(0, descuento.calcular(0, false), 0.001);
    }

    @Test
    void montoNegativo_noGeneraTotalNegativo() {
        assertEquals(0, descuento.calcular(-10, false), 0.001);
    }

    @Test
    void caminoB_montoBajoSinCliente() {
        assertEquals(50, descuento.calcular(50, false), 0.001);
    }

    @Test
    void limiteExactoCien_noAplicaDiezPorCiento() {
        assertEquals(100, descuento.calcular(100, false), 0.001);
    }

    @Test
    void caminoC_montoMayorACienSinCliente() {
        assertEquals(180, descuento.calcular(200, false), 0.001);
    }

    @Test
    void caminoD_montoBajoCliente() {
        assertEquals(47.5, descuento.calcular(50, true), 0.001);
    }

    @Test
    void montoAltoCliente_aplicaQuincePorCiento() {
        assertEquals(170, descuento.calcular(200, true), 0.001);
    }
}
