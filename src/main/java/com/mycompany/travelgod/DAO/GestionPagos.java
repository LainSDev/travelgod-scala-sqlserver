package com.travelgod.DAO;

import com.travelgod.modelo.Pago;
import com.travelgod.util.ArchivoUtil;
import com.travelgod.util.Constantes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Pagos.
 */
public class GestionPagos {

    public void crear(Pago pago) throws IOException {
        String linea = pago.getIdPago() + Constantes.SEPARADOR +
                pago.getIdReserva() + Constantes.SEPARADOR +
                pago.getFecha() + Constantes.SEPARADOR +
                pago.getMonto() + Constantes.SEPARADOR +
                pago.getMetodoPago();
        ArchivoUtil.agregarLinea(Constantes.ARCHIVO_PAGOS, linea);
    }

    public List<Pago> leer() throws IOException {
        List<Pago> pagos = new ArrayList<>();
        List<String> lineas = ArchivoUtil.leerArchivo(Constantes.ARCHIVO_PAGOS);
        for (String linea : lineas) {
            String[] datos = linea.split(Constantes.SEPARADOR);
            if (datos.length >= 5) {
                pagos.add(new Pago(datos[0], datos[1], datos[2],
                        Double.parseDouble(datos[3]),
                        datos[4]));
            }
        }
        return pagos;
    }
}
