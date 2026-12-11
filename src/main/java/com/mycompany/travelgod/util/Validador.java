package com.travelgod.util;

/**
 * Clase utilitaria para validaciones.
 * Proporciona métodos estáticos para verificar el formato de cadenas de texto (strings), 
 * como si son números válidos o enteros.
 */
public class Validador {
/**
     * Verifica si una cadena de texto representa un número válido (puede ser decimal).
     *
     * @param str La cadena de texto a validar.
     * @return true si la cadena puede ser parseada como un Double, false en caso contrario.
     */
    public static boolean esNumero(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;// Si ocurre una excepción, la cadena no tiene el formato numérico correcto.
        }
    }
//Verifica si una cadena de texto representa un número entero válido.
    public static boolean esEntero(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
