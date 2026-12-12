package travelgod.adaptativo.plugins.java;

import java.math.BigDecimal;
import java.math.RoundingMode;
import travelgod.adaptativo.api.ContextoAdaptacion;
import travelgod.adaptativo.api.ResultadoEstrategia;
import travelgod.adaptativo.api.Strategy;

public class EstrategiaSegura implements Strategy<Double, Double> {

    @Override
    public String id() {
        return "JAVA_SEGURA";
    }

    @Override
    public boolean supports(ContextoAdaptacion contexto) {
        return contexto.getCantidadElementos() < 5 && contexto.getLatenciaMs() < 800L;
    }

    @Override
    public ResultadoEstrategia<Double> execute(Double montoBase) {
        BigDecimal total = BigDecimal.valueOf(montoBase)
                .setScale(2, RoundingMode.HALF_UP);
        return new ResultadoEstrategia<>(
                total.doubleValue(),
                id(),
                "Regla estandar (< 5 elementos y latencia < 800 ms): ejecucion segura en Java"
        );
    }
}