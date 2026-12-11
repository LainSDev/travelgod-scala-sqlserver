package com.travelgod.DAO;

import com.travelgod.modelo.Paquete;
import com.travelgod.util.ArchivoUtil;
import com.travelgod.util.Constantes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Paquetes Turísticos (CRUD Completo).
 */
public class GestionPaquetes {

    public void crear(Paquete paquete) throws IOException {
        String linea = paquete.getCodigo() + Constantes.SEPARADOR +
                paquete.getNombre() + Constantes.SEPARADOR +
                paquete.getIdCategoria() + Constantes.SEPARADOR +
                paquete.getDestino() + Constantes.SEPARADOR +
                paquete.getDuracion() + Constantes.SEPARADOR +
                paquete.getIncluye() + Constantes.SEPARADOR +
                paquete.getPrecio() + Constantes.SEPARADOR +
                paquete.getCupoMaximo() + Constantes.SEPARADOR +
                paquete.getFechaSalida() + Constantes.SEPARADOR +
                paquete.getObservaciones() + Constantes.SEPARADOR +
                paquete.getCupoActual();
        ArchivoUtil.agregarLinea(Constantes.ARCHIVO_PAQUETES, linea);
    }

    public List<Paquete> leer() throws IOException {
        List<Paquete> paquetes = new ArrayList<>();
        List<String> lineas = ArchivoUtil.leerArchivo(Constantes.ARCHIVO_PAQUETES);
        for (String linea : lineas) {
            String[] datos = linea.split(Constantes.SEPARADOR);
            if (datos.length >= 11) {
                paquetes.add(new Paquete(datos[0], datos[1], datos[2], datos[3],
                        Integer.parseInt(datos[4]), datos[5],
                        Double.parseDouble(datos[6]),
                        Integer.parseInt(datos[7]),
                        datos[8], datos[9],
                        Integer.parseInt(datos[10])));
            }
        }
        return paquetes;
    }

    public Paquete buscar(String codigo) throws IOException {
        List<Paquete> lista = leer();
        for (Paquete p : lista) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public void modificar(Paquete paqueteModificado) throws IOException {
        List<Paquete> lista = leer();
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equals(paqueteModificado.getCodigo())) {
                lista.set(i, paqueteModificado);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarLista(lista);
        }
    }

    public void eliminar(String codigo) throws IOException {
        List<Paquete> lista = leer();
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

    public void actualizarCupo(String codigo, int cantidad) throws IOException {
        List<Paquete> lista = leer();
        boolean encontrado = false;
        for (Paquete p : lista) {
            if (p.getCodigo().equals(codigo)) {
                p.setCupoActual(p.getCupoActual() + cantidad);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarLista(lista);
        }
    }

    private void guardarLista(List<Paquete> lista) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Paquete p : lista) {
            String linea = p.getCodigo() + Constantes.SEPARADOR +
                    p.getNombre() + Constantes.SEPARADOR +
                    p.getIdCategoria() + Constantes.SEPARADOR +
                    p.getDestino() + Constantes.SEPARADOR +
                    p.getDuracion() + Constantes.SEPARADOR +
                    p.getIncluye() + Constantes.SEPARADOR +
                    p.getPrecio() + Constantes.SEPARADOR +
                    p.getCupoMaximo() + Constantes.SEPARADOR +
                    p.getFechaSalida() + Constantes.SEPARADOR +
                    p.getObservaciones() + Constantes.SEPARADOR +
                    p.getCupoActual();
            lineas.add(linea);
        }
        ArchivoUtil.escribirArchivo(Constantes.ARCHIVO_PAQUETES, lineas);
    }
}
