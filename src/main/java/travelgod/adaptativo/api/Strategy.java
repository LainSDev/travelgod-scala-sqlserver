package travelgod.adaptativo.api;

public interface Strategy<I, O> {
    String id();
    boolean supports(ContextoAdaptacion contexto);
    ResultadoEstrategia<O> execute(I input);
}