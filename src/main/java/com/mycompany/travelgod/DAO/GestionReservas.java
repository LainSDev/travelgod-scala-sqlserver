package com.travelgod.DAO;

import com.travelgod.modelo.Reserva;
import com.travelgod.util.ArchivoUtil;
import com.travelgod.util.Constantes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Reservas.
 */
public class GestionReservas {

    public void crear(Reserva reserva) throws IOException {
        String linea = reserva.getIdReserva() + Constantes.SEPARADOR +
                reserva.getDniCliente() + Constantes.SEPARADOR +
                reserva.getCodigoPaquete() + Constantes.SEPARADOR +
                reserva.getCantidadPersonas() + Constantes.SEPARADOR +
                reserva.getMontoTotal() + Constantes.SEPARADOR +
                reserva.getEstado();
        ArchivoUtil.agregarLinea(Constantes.ARCHIVO_RESERVAS, linea);
    }

    public List<Reserva> leer() throws IOException {
        List<Reserva> reservas = new ArrayList<>();
        List<String> lineas = ArchivoUtil.leerArchivo(Constantes.ARCHIVO_RESERVAS);
        for (String linea : lineas) {
            String[] datos = linea.split(Constantes.SEPARADOR);
            if (datos.length >= 6) {
                reservas.add(new Reserva(datos[0], datos[1], datos[2],
                        Integer.parseInt(datos[3]),
                        Double.parseDouble(datos[4]),
                        datos[5]));
            }
        }
        return reservas;
    }

    public Reserva buscar(String idReserva) throws IOException {
        List<Reserva> lista = leer();
        for (Reserva r : lista) {
            if (r.getIdReserva().equals(idReserva)) {
                return r;
            }
        }
        return null;
    }

    public void actualizarEstado(String idReserva, String nuevoEstado) throws IOException {
        List<Reserva> lista = leer();
        boolean encontrado = false;
        for (Reserva r : lista) {
            if (r.getIdReserva().equals(idReserva)) {
                r.setEstado(nuevoEstado);
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            List<String> lineas = new ArrayList<>();
            for (Reserva r : lista) {
                String linea = r.getIdReserva() + Constantes.SEPARADOR +
                        r.getDniCliente() + Constantes.SEPARADOR +
                        r.getCodigoPaquete() + Constantes.SEPARADOR +
                        r.getCantidadPersonas() + Constantes.SEPARADOR +
                        r.getMontoTotal() + Constantes.SEPARADOR +
                        r.getEstado();
                lineas.add(linea);
            }
            ArchivoUtil.escribirArchivo(Constantes.ARCHIVO_RESERVAS, lineas);
        }
    }
}
