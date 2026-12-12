package travelgod.adaptativo.core;

import java.util.List;
import travelgod.adaptativo.api.ContextoAdaptacion;
import travelgod.adaptativo.api.ResultadoEstrategia;
import travelgod.adaptativo.api.Strategy;

public class SelectorAdaptativo {

    private static final String CLASE_RAPIDA =
            "travelgod.adaptativo.plugins.java.EstrategiaRapida";
    private static final String CLASE_SEGURA =
            "travelgod.adaptativo.plugins.java.EstrategiaSegura";
    private static final String CLASE_PRECISA_SCALA =
            "travelgod.adaptativo.plugins.scala.EstrategiaPrecisa";

    public ResultadoEstrategia<Double> resolver(ContextoAdaptacion contexto, double montoBase) {
        String claseElegida = decidirClasePorReglas(contexto);
        Strategy<Double, Double> estrategia = CargadorEstrategiaReflection.cargar(claseElegida);

        if (!estrategia.supports(contexto)) {
            estrategia = elegirCompatible(contexto, List.of(CLASE_SEGURA, CLASE_RAPIDA, CLASE_PRECISA_SCALA));
        }

        ResultadoEstrategia<Double> resultado = estrategia.execute(montoBase);
        System.out.println("[ADAPTATIVO] Estrategia: " + resultado.getEstrategiaId()
                + " | Clase: " + estrategia.getClass().getName()
                + " | Resultado: " + resultado.getValor()
                + " | Motivo: " + resultado.getMotivo());
        return resultado;
    }

    private String decidirClasePorReglas(ContextoAdaptacion contexto) {
        // Regla 1: alta latencia -> estrategia rápida en Java
        if (contexto.getLatenciaMs() >= 800L) {
            return CLASE_RAPIDA;
        }
        // Regla 2: volumen alto de elementos -> estrategia precisa en Scala
        if (contexto.getCantidadElementos() >= 5) {
            return CLASE_PRECISA_SCALA;
        }
        // Caso normal -> estrategia segura en Java
        return CLASE_SEGURA;
    }

    private Strategy<Double, Double> elegirCompatible(
            ContextoAdaptacion contexto, List<String> candidatas) {
        for (String nombreClase : candidatas) {
            Strategy<Double, Double> candidata = CargadorEstrategiaReflection.cargar(nombreClase);
            if (candidata.supports(contexto)) {
                return candidata;
            }
        }
        return CargadorEstrategiaReflection.cargar(CLASE_SEGURA);
    }
}