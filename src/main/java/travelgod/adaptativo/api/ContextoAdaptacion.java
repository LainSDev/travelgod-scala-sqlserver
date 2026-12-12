package travelgod.adaptativo.api;

public class ContextoAdaptacion {
    private final int cantidadElementos;
    private final long latenciaMs;

    public ContextoAdaptacion(int cantidadElementos, long latenciaMs) {
        this.cantidadElementos = cantidadElementos;
        this.latenciaMs = latenciaMs;
    }

    public int getCantidadElementos() {
        return cantidadElementos;
    }

    public long getLatenciaMs() {
        return latenciaMs;
    }
}