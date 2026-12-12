package travelgod.adaptativo.plugins.java;

import java.math.BigDecimal;
import java.math.RoundingMode;
import travelgod.adaptativo.api.ContextoAdaptacion;
import travelgod.adaptativo.api.ResultadoEstrategia;
import travelgod.adaptativo.api.Strategy;

public class EstrategiaRapida implements Strategy<Double, Double> {

    @Override
    public String id() {
        return "JAVA_RAPIDA";
    }

    @Override
    public boolean supports(ContextoAdaptacion contexto) {
        return contexto.getLatenciaMs() >= 800L;
    }

    @Override
    public ResultadoEstrategia<Double> execute(Double montoBase) {
        BigDecimal total = BigDecimal.valueOf(montoBase * 0.97)
                .setScale(2, RoundingMode.HALF_UP);
        return new ResultadoEstrategia<>(
                total.doubleValue(),
                id(),
                "Regla de alta latencia (>= 800 ms): respuesta rapida en Java"
        );
    }
}