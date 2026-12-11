package com.travelgod.vista;

import com.travelgod.DAO.GestionCategorias;
import com.travelgod.DAO.GestionClientes;
import com.travelgod.DAO.GestionPaquetes;
import com.travelgod.modelo.Categoria;
import com.travelgod.modelo.Cliente;
import com.travelgod.modelo.Paquete;
import java.io.IOException;
import java.util.Scanner;

/**
 * Menú de Mantenimientos (CRUD Completo).
 */
public class MenuMantenimiento {

    private Scanner scanner;
    private GestionClientes gestionClientes;
    private GestionCategorias gestionCategorias;
    private GestionPaquetes gestionPaquetes;

    public MenuMantenimiento() {
        this.scanner = new Scanner(System.in);
        this.gestionClientes = new GestionClientes();
        this.gestionCategorias = new GestionCategorias();
        this.gestionPaquetes = new GestionPaquetes();
    }
//Puntero this que hace referencia asi mismo, gestionclienes= new gestion clientes
    
    //Menu de opciones
    public void mostrar() {
        int opcion = 0;
        do {
            System.out.println("\n--- MANTENIMIENTOS ---");
            System.out.println("1. Gestionar Clientes");
            System.out.println("2. Gestionar Categorías");
            System.out.println("3. Gestionar Paquetes");
            System.out.println("4. Volver");
            System.out.print("Seleccione: ");
            //Muestra las multiples opciones, da mensaje de error si no es valido
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        subMenuClientes();
                        break;
                    case 2:
                        subMenuCategorias();
                        break;
                    case 3:
                        subMenuPaquetes();
                        break;
                    case 4:
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número.");
            }
        } while (opcion != 4);
    }
    //Sub menus y sus opciones
    // --- Sub menú CLIENTES ---
    private void subMenuClientes() {
        System.out.println("\n[Gestión de Clientes]");
        System.out.println("1. Registrar");
        System.out.println("2. Buscar");
        System.out.println("3. Modificar");
        System.out.println("4. Eliminar");
        System.out.print("Opción: ");
        String op = scanner.nextLine();

        try {
            switch (op) {
                case "1":
                    registrarCliente();
                    break;
                case "2":
                    buscarCliente();
                    break;
                case "3":
                    modificarCliente();
                    break;
                case "4":
                    eliminarCliente();
                    break;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
//Métodos y uso de condicionales, toma funciones de la clase Gestion
    private void registrarCliente() throws IOException {
        System.out.println("DNI: ");
        String dni = scanner.nextLine();
        if (gestionClientes.buscar(dni) != null) {
            System.out.println("El cliente ya existe.");
            return;
        }

        Cliente c = leerDatosCliente(dni);
        gestionClientes.crear(c);
        System.out.println("Cliente registrado.");
    }

    private void buscarCliente() throws IOException {
        System.out.print("DNI a buscar: ");
        String dni = scanner.nextLine();
        Cliente c = gestionClientes.buscar(dni);
        if (c != null)
            System.out.println("Encontrado: " + c.getNombres() + " " + c.getApellidos());
        else
            System.out.println("No encontrado.");
    }

    private void modificarCliente() throws IOException {
        System.out.print("DNI a modificar: ");
        String dni = scanner.nextLine();
        Cliente c = gestionClientes.buscar(dni);
        if (c == null) {
            System.out.println("No encontrado.");
            return;
        }

        System.out.println("Ingrese nuevos datos (DNI no se cambia):");
        Cliente nuevo = leerDatosCliente(dni);
        gestionClientes.modificar(nuevo);
        System.out.println("Cliente modificado.");
    }

    private void eliminarCliente() throws IOException {
        System.out.print("DNI a eliminar: ");
        String dni = scanner.nextLine();
        gestionClientes.eliminar(dni);
        System.out.println("Cliente eliminado (si existía).");
    }

    private Cliente leerDatosCliente(String dni) {
        System.out.print("Nombres: ");
        String nom = scanner.nextLine();
        System.out.print("Apellidos: ");
        String ape = scanner.nextLine();
        System.out.print("Fecha Nacimiento: ");
        String fec = scanner.nextLine();
        System.out.print("Dirección: ");
        String dir = scanner.nextLine();
        System.out.print("Teléfono: ");
        String tel = scanner.nextLine();
        System.out.print("Correo: ");
        String cor = scanner.nextLine();
        System.out.print("Nacionalidad: ");
        String nac = scanner.nextLine();
        System.out.print("Pasaporte: ");
        String pas = scanner.nextLine();
        //Devuelve/retorna parámetros para el constructor
        return new Cliente(dni, nom, ape, fec, dir, tel, cor, nac, pas);
    }

    // --- Sub menu CATEGORIAS ---
    private void subMenuCategorias() {
        System.out.println("\n[Gestión de Categorías]");
        System.out.println("1. Registrar");
        System.out.println("2. Buscar");
        System.out.println("3. Modificar");
        System.out.println("4. Eliminar");
        System.out.print("Opción: ");
        String op = scanner.nextLine();

        try {
            switch (op) {
                case "1":
                    registrarCategoria();
                    break;
                case "2":
                    buscarCategoria();
                    break;
                case "3":
                    modificarCategoria();
                    break;
                case "4":
                    eliminarCategoria();
                    break;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void registrarCategoria() throws IOException {
        System.out.print("Código: ");
        String cod = scanner.nextLine();
        if (gestionCategorias.buscar(cod) != null) {
            System.out.println("Ya existe.");
            return;
        }
        Categoria c = leerDatosCategoria(cod);
        gestionCategorias.crear(c);
        System.out.println("Categoría registrada.");
    }

    private void buscarCategoria() throws IOException {
        System.out.print("Código: ");
        String cod = scanner.nextLine();
        Categoria c = gestionCategorias.buscar(cod);
        if (c != null)
            System.out.println("Encontrada: " + c.getNombre());
        else
            System.out.println("No encontrada.");
    }

    private void modificarCategoria() throws IOException {
        System.out.print("Código a modificar: ");
        String cod = scanner.nextLine();
        if (gestionCategorias.buscar(cod) == null) {
            System.out.println("No existe.");
            return;
        }
        Categoria c = leerDatosCategoria(cod);
        gestionCategorias.modificar(c);
        System.out.println("Categoría modificada.");
    }

    private void eliminarCategoria() throws IOException {
        System.out.print("Código a eliminar: ");
        String cod = scanner.nextLine();
        gestionCategorias.eliminar(cod);
        System.out.println("Categoría eliminada.");
    }

    private Categoria leerDatosCategoria(String codigo) {
        System.out.print("Nombre: ");
        String nom = scanner.nextLine();
        System.out.print("Descripción: ");
        String des = scanner.nextLine();
        return new Categoria(codigo, nom, des);
    }

    // --- PAQUETES ---
    private void subMenuPaquetes() {
        System.out.println("\n[Gestión de Paquetes]");
        System.out.println("1. Registrar");
        System.out.println("2. Buscar");
        System.out.println("3. Modificar");
        System.out.println("4. Eliminar");
        System.out.print("Opción: ");
        String op = scanner.nextLine();

        try {
            switch (op) {
                case "1":
                    registrarPaquete();
                    break;
                case "2":
                    buscarPaquete();
                    break;
                case "3":
                    modificarPaquete();
                    break;
                case "4":
                    eliminarPaquete();
                    break;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void registrarPaquete() throws IOException {
        System.out.print("Código: ");
        String cod = scanner.nextLine();
        if (gestionPaquetes.buscar(cod) != null) {
            System.out.println("Ya existe.");
            return;
        }
        Paquete p = leerDatosPaquete(cod);
        gestionPaquetes.crear(p);
        System.out.println("Paquete registrado.");
    }

    private void buscarPaquete() throws IOException {
        System.out.print("Código: ");
        String cod = scanner.nextLine();
        Paquete p = gestionPaquetes.buscar(cod);
        if (p != null)
            System.out.println("Encontrado: " + p.getNombre() + " - " + p.getDestino());
        else
            System.out.println("No encontrado.");
    }

    private void modificarPaquete() throws IOException {
        System.out.print("Código a modificar: ");
        String cod = scanner.nextLine();
        Paquete pAnt = gestionPaquetes.buscar(cod);
        if (pAnt == null) {
            System.out.println("No existe.");
            return;
        }

        Paquete p = leerDatosPaquete(cod);
        p.setCupoActual(pAnt.getCupoActual()); // Mantener cupo actual
        gestionPaquetes.modificar(p);
        System.out.println("Paquete modificado.");
    }

    private void eliminarPaquete() throws IOException {
        System.out.print("Código a eliminar: ");
        String cod = scanner.nextLine();
        gestionPaquetes.eliminar(cod);
        System.out.println("Paquete eliminado.");
    }

    private Paquete leerDatosPaquete(String codigo) {
        System.out.print("Nombre: ");
        String nom = scanner.nextLine();
        System.out.print("ID Categoría: ");
        String cat = scanner.nextLine();
        System.out.print("Destino: ");
        String dest = scanner.nextLine();
        System.out.print("Duración (días): ");
        int dur = Integer.parseInt(scanner.nextLine());
        System.out.print("Incluye: ");
        String inc = scanner.nextLine();
        System.out.print("Precio: ");
        double pre = Double.parseDouble(scanner.nextLine());
        System.out.print("Cupo Máximo: ");
        int cup = Integer.parseInt(scanner.nextLine());
        System.out.print("Fecha Salida: ");
        String fec = scanner.nextLine();
        System.out.print("Observaciones: ");
        String obs = scanner.nextLine();
        return new Paquete(codigo, nom, cat, dest, dur, inc, pre, cup, fec, obs, 0);
    }
}
