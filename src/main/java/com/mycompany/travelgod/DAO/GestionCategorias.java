package com.travelgod.DAO;// Define el paquete al que pertenece la clase (Capa de Acceso a Datos - DAO).

import com.travelgod.modelo.Categoria;// Define el paquete al que pertenece la clase (Capa de Acceso a Datos - DAO).
import com.travelgod.util.ArchivoUtil;// Importa la clase utilitaria para el manejo de archivos (lectura/escritura).
import com.travelgod.util.Constantes;// Importa las constantes del sistema (rutas de archivos y separador).
import java.io.IOException;// Importa la excepción para manejar errores de entrada/salida.
import java.util.ArrayList;// Importa ArrayList para manejar colecciones de objetos.
import java.util.List;// Importa List para la interfaz de colecciones.

/**
 * Gestión de Categorías (CRUD Completo).
 *  Clase Data Access Object (DAO) encargada de realizar las operaciones CRUD
 * para la entidad Categoria, persistiendo los datos en un archivo de texto plano.
 */

public class GestionCategorias {
/**
     * Crea un nuevo registro de Categoría, agregando la información al final del archivo.
     * Serializa el objeto Categoria a una línea de texto con formato CSV.
     * @param categoria El objeto Categoria a guardar.
     * @throws IOException Si ocurre un error al intentar escribir en el archivo.
     */
    public void crear(Categoria categoria) throws IOException {
        String linea = categoria.getCodigo() + Constantes.SEPARADOR +
                categoria.getNombre() + Constantes.SEPARADOR +
                categoria.getDescripcion();
        ArchivoUtil.agregarLinea(Constantes.ARCHIVO_CATEGORIAS, linea);
    }

    public List<Categoria> leer() throws IOException {
        List<Categoria> categorias = new ArrayList<>();
        List<String> lineas = ArchivoUtil.leerArchivo(Constantes.ARCHIVO_CATEGORIAS);
        for (String linea : lineas) {
            String[] datos = linea.split(Constantes.SEPARADOR);
            if (datos.length >= 3) {
                categorias.add(new Categoria(datos[0], datos[1], datos[2]));
            }
        }
        return categorias;
    }

    public Categoria buscar(String codigo) throws IOException {
        List<Categoria> lista = leer();
        for (Categoria c : lista) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public void modificar(Categoria categoriaModificada) throws IOException {
        List<Categoria> lista = leer();
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equals(categoriaModificada.getCodigo())) {
                lista.set(i, categoriaModificada);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarLista(lista);
        }
    }

    public void eliminar(String codigo) throws IOException {
        List<Categoria> lista = leer();
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equals(codigo)) {
                lista.remove(i);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarLista(lista);
        }
    }

    private void guardarLista(List<Categoria> lista) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Categoria c : lista) {
            String linea = c.getCodigo() + Constantes.SEPARADOR +
                    c.getNombre() + Constantes.SEPARADOR +
                    c.getDescripcion();
            lineas.add(linea);
        }
           // Sobrescribe el archivo de categorías completo con la lista de líneas actualizada.
        ArchivoUtil.escribirArchivo(Constantes.ARCHIVO_CATEGORIAS, lineas);
    }
}
