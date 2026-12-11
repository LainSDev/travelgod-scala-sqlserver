package com.travelgod.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase utilitaria para el manejo de archivos de texto.
 * Encapsula la lógica de lectura y escritura.
 */
public class ArchivoUtil {

    /**
     * Lee todas las líneas de un archivo.
     * 
     * @param rutaArchivo Ruta del archivo a leer.
     * @return Lista de Strings con las líneas del archivo.
     * @throws IOException Si ocurre un error de lectura.
     */
    public static List<String> leerArchivo(String rutaArchivo) throws IOException {
        List<String> lineas = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            // Si no existe, intentamos crearlo vacío para evitar errores futuros
            archivo.getParentFile().mkdirs();
            archivo.createNewFile();
            return lineas;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    /**
     * Escribe una lista de líneas en un archivo (sobrescribe todo).
     * 
     * @param rutaArchivo Ruta del archivo.
     * @param lineas      Lista de líneas a escribir.
     * @throws IOException Si ocurre un error de escritura.
     */
    public static void escribirArchivo(String rutaArchivo, List<String> lineas) throws IOException {
        File archivo = new File(rutaArchivo);
        archivo.getParentFile().mkdirs(); // Asegurar que el directorio exista

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
        }
    }

    /**
     * Agrega una línea al final de un archivo.
     * 
     * @param rutaArchivo Ruta del archivo.
     * @param linea       Línea a agregar.
     * @throws IOException Si ocurre un error de escritura.
     */
    public static void agregarLinea(String rutaArchivo, String linea) throws IOException {
        File archivo = new File(rutaArchivo);
        archivo.getParentFile().mkdirs();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))) {
            bw.write(linea);
            bw.newLine();
        }
    }
}
