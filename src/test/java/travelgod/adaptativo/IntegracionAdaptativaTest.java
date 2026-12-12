package travelgod.adaptativo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import travelgod.adaptativo.api.ContextoAdaptacion;
import travelgod.adaptativo.api.ResultadoEstrategia;
import travelgod.adaptativo.api.Strategy;
import travelgod.adaptativo.core.CargadorEstrategiaReflection;
import travelgod.adaptativo.core.SelectorAdaptativo;

class IntegracionAdaptativaTest {

    @Test
    void integracionReflectionConEstrategiaScala() {
        Strategy<Double, Double> estrategia = CargadorEstrategiaReflection.cargar(
                "travelgod.adaptativo.plugins.scala.EstrategiaPrecisa"
        );
        ContextoAdaptacion ctx = new ContextoAdaptacion(5, 100L);

        ResultadoEstrategia<Double> res = estrategia.execute(200.0);

        assertNotNull(res);
        assertEquals("SCALA_PRECISA", res.getEstrategiaId());
        assertEquals(184.0, res.getValor());
    }

    @Test
    void integracionMenuYSelectorEnEscenarioGrupal() {
        SelectorAdaptativo selector = new SelectorAdaptativo();
        ContextoAdaptacion ctx = new ContextoAdaptacion(7, 120L);

        ResultadoEstrategia<Double> res = selector.resolver(ctx, 1500.0);

        assertEquals("SCALA_PRECISA", res.getEstrategiaId());
        assertEquals(1380.0, res.getValor());
    }

    @Test
    void cargadorRechazaClaseQueNoImplementaStrategy() {
        assertThrows(IllegalArgumentException.class, () ->
                CargadorEstrategiaReflection.cargar("java.lang.String")
        );
    }
}