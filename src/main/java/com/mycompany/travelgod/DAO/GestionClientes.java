package com.travelgod.DAO;

import com.travelgod.modelo.Cliente;
import com.travelgod.util.ArchivoUtil;
import com.travelgod.util.Constantes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Clientes (CRUD Completo).
 */
public class GestionClientes {

    public void crear(Cliente cliente) throws IOException {
        String linea = cliente.getDni() + Constantes.SEPARADOR +
                cliente.getNombres() + Constantes.SEPARADOR +
                cliente.getApellidos() + Constantes.SEPARADOR +
                cliente.getFechaNacimiento() + Constantes.SEPARADOR +
                cliente.getDireccion() + Constantes.SEPARADOR +
                cliente.getTelefono() + Constantes.SEPARADOR +
                cliente.getCorreo() + Constantes.SEPARADOR +
                cliente.getNacionalidad() + Constantes.SEPARADOR +
                cliente.getNumeroPasaporte();
        ArchivoUtil.agregarLinea(Constantes.ARCHIVO_CLIENTES, linea);
    }

    public List<Cliente> leer() throws IOException {
        List<Cliente> clientes = new ArrayList<>();
        List<String> lineas = ArchivoUtil.leerArchivo(Constantes.ARCHIVO_CLIENTES);
        for (String linea : lineas) {
            String[] datos = linea.split(Constantes.SEPARADOR);
            if (datos.length >= 9) {
                clientes.add(new Cliente(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
                        datos[8]));
            }
        }
        return clientes;
    }

    public Cliente buscar(String dni) throws IOException {
        List<Cliente> clientes = leer();
        for (Cliente c : clientes) {
            if (c.getDni().equals(dni)) {
                return c;
            }
        }
        return null;
    }

    public void modificar(Cliente clienteModificado) throws IOException {
        List<Cliente> clientes = leer();
        boolean encontrado = false;
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getDni().equals(clienteModificado.getDni())) {
                clientes.set(i, clienteModificado);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarLista(clientes);
        }
    }

    public void eliminar(String dni) throws IOException {
        List<Cliente> clientes = leer();
        boolean encontrado = false;
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getDni().equals(dni)) {
                clientes.remove(i);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarLista(clientes);
        }
    }

    private void guardarLista(List<Cliente> clientes) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Cliente c : clientes) {
            String linea = c.getDni() + Constantes.SEPARADOR +
                    c.getNombres() + Constantes.SEPARADOR +
                    c.getApellidos() + Constantes.SEPARADOR +
                    c.getFechaNacimiento() + Constantes.SEPARADOR +
                    c.getDireccion() + Constantes.SEPARADOR +
                    c.getTelefono() + Constantes.SEPARADOR +
                    c.getCorreo() + Constantes.SEPARADOR +
                    c.getNacionalidad() + Constantes.SEPARADOR +
                    c.getNumeroPasaporte();
            lineas.add(linea);
        }
        ArchivoUtil.escribirArchivo(Constantes.ARCHIVO_CLIENTES, lineas);
    }
}
