package travelgod.util;
/**
 * Clase utilitaria para validaciones de entradas y parámetros.
 */
public class Validador {

    public static boolean noVacio(String str) {
        return str != null && !str.trim().isEmpty();
    }

    public static boolean esNumero(String str) {
        if (!noVacio(str)) {
            return false;
        }
        try {
            double valor = Double.parseDouble(str.trim());
            return Double.isFinite(valor);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean esEntero(String str) {
        if (!noVacio(str)) {
            return false;
        }
        try {
            Integer.parseInt(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}