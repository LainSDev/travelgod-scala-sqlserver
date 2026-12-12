package travelgod.adaptativo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import travelgod.adaptativo.api.ContextoAdaptacion;
import travelgod.adaptativo.api.ResultadoEstrategia;
import travelgod.adaptativo.core.SelectorAdaptativo;

class SelectorAdaptativoTest {

    @Test
    void escenario1_debeElegirEstrategiaSeguraEnJava() {
        SelectorAdaptativo selector = new SelectorAdaptativo();
        ContextoAdaptacion ctx = new ContextoAdaptacion(2, 150L);

        ResultadoEstrategia<Double> res = selector.resolver(ctx, 500.0);

        assertEquals("JAVA_SEGURA", res.getEstrategiaId());
        assertEquals(500.0, res.getValor());
    }

    @Test
    void escenario2_debeElegirEstrategiaRapidaPorLatencia() {
        SelectorAdaptativo selector = new SelectorAdaptativo();
        ContextoAdaptacion ctx = new ContextoAdaptacion(2, 950L);

        ResultadoEstrategia<Double> res = selector.resolver(ctx, 500.0);

        assertEquals("JAVA_RAPIDA", res.getEstrategiaId());
        assertEquals(485.0, res.getValor());
    }

    @Test
    void escenario3_debeElegirEstrategiaPrecisaEnScalaPorVolumen() {
        SelectorAdaptativo selector = new SelectorAdaptativo();
        ContextoAdaptacion ctx = new ContextoAdaptacion(6, 200L);

        ResultadoEstrategia<Double> res = selector.resolver(ctx, 1000.0);

        assertEquals("SCALA_PRECISA", res.getEstrategiaId());
        assertEquals(920.0, res.getValor());
    }
}