package travelgod.adaptativo.core;

import travelgod.adaptativo.api.Strategy;

public class CargadorEstrategiaReflection {

    @SuppressWarnings("unchecked")
    public static <I, O> Strategy<I, O> cargar(String nombreClase) {
        try {
            Class<?> clazz = Class.forName(nombreClase);
            if (!Strategy.class.isAssignableFrom(clazz)) {
                throw new IllegalArgumentException(
                        "La clase " + nombreClase + " no implementa Strategy"
                );
            }
            Object instancia = clazz.getDeclaredConstructor().newInstance();
            return (Strategy<I, O>) instancia;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(
                    "No se pudo instanciar la estrategia mediante Reflection: " + nombreClase, e
            );
        }
    }
}