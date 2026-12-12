package travelgod.adaptativo.api;

public class ResultadoEstrategia<O> {
    private final O valor;
    private final String estrategiaId;
    private final String motivo;

    public ResultadoEstrategia(O valor, String estrategiaId, String motivo) {
        this.valor = valor;
        this.estrategiaId = estrategiaId;
        this.motivo = motivo;
    }
    public O getValor() {
        return valor;
    }
    public String getEstrategiaId() {
        return estrategiaId;
    }
    public String getMotivo() {
        return motivo;
    }
}