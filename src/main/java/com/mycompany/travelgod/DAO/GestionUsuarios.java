package com.travelgod.DAO;

import com.travelgod.util.ArchivoUtil;
import com.travelgod.util.Constantes;
import java.io.IOException;
import java.util.List;

/**
 * Gestión de Usuarios (Login).
 */
public class GestionUsuarios {

    public boolean validarLogin(String usuario, String contrasena) {
        try {
            List<String> lineas = ArchivoUtil.leerArchivo(Constantes.ARCHIVO_USUARIOS);

            // Si el archivo está vacío o no existe, permitir admin por defecto
            if (lineas.isEmpty()) {
                if (usuario.equals("admin") && contrasena.equals("admin123")) {
                    // Crear el usuario admin en el archivo si no existe
                    ArchivoUtil.agregarLinea(Constantes.ARCHIVO_USUARIOS, "admin,admin123");
                    return true;
                }
            }

            for (String linea : lineas) {
                String[] datos = linea.split(Constantes.SEPARADOR);
                if (datos.length >= 2) {
                    if (datos[0].equals(usuario) && datos[1].equals(contrasena)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer usuarios: " + e.getMessage());
        }
        return false;
    }
}
