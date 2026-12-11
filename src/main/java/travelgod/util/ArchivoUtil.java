package travelgod.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase utilitaria para lectura y escritura de archivos de texto/JSON/registro.
 */
public class ArchivoUtil {

    private static void asegurarDirectorioPadre(File archivo) {
        File padre = archivo.getParentFile();
        if (padre != null && !padre.exists()) {
            padre.mkdirs();
        }
    }

    public static List<String> leerArchivo(String rutaArchivo) throws IOException {
        List<String> lineas = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            asegurarDirectorioPadre(archivo);
            archivo.createNewFile();
            return lineas;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    public static void escribirArchivo(String rutaArchivo, List<String> lineas) throws IOException {
        File archivo = new File(rutaArchivo);
        asegurarDirectorioPadre(archivo);

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
        }
    }

    public static void agregarLinea(String rutaArchivo, String linea) throws IOException {
        File archivo = new File(rutaArchivo);
        asegurarDirectorioPadre(archivo);

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo, true), StandardCharsets.UTF_8))) {
            bw.write(linea);
            bw.newLine();
        }
    }
}