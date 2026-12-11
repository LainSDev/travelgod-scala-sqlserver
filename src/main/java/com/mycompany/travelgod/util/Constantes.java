package com.travelgod.util;

import java.io.File;

/**
 * Clase para definir constantes globales del sistema.
 * Define las rutas de los archivos y separadores.
 */
public class Constantes {

    // Directorio base para los archivos
    public static final String DIRECTORIO_ARCHIVOS = "archivos";

    // Nombres de archivos
    public static final String ARCHIVO_USUARIOS = DIRECTORIO_ARCHIVOS + File.separator + "usuarios.txt";
    public static final String ARCHIVO_CLIENTES = DIRECTORIO_ARCHIVOS + File.separator + "clientes.txt";
    public static final String ARCHIVO_CATEGORIAS = DIRECTORIO_ARCHIVOS + File.separator + "categorias.txt";
    public static final String ARCHIVO_PAQUETES = DIRECTORIO_ARCHIVOS + File.separator + "paquetes.txt";
    public static final String ARCHIVO_RESERVAS = DIRECTORIO_ARCHIVOS + File.separator + "reservas.txt";
    public static final String ARCHIVO_PAGOS = DIRECTORIO_ARCHIVOS + File.separator + "pagos.txt";

    // Separador para archivos CSV
    public static final String SEPARADOR = ",";
}
