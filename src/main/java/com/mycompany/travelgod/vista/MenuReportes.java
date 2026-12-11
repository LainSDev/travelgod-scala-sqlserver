package com.travelgod.vista;

import com.travelgod.DAO.GestionPagos;
import com.travelgod.DAO.GestionReservas;
import com.travelgod.modelo.Pago;
import com.travelgod.modelo.Reserva;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Menú de Reportes.
 */
public class MenuReportes {

    private Scanner scanner;
    private GestionReservas gestionReservas;
    private GestionPagos gestionPagos;

    public MenuReportes() {
        this.scanner = new Scanner(System.in);
        this.gestionReservas = new GestionReservas();
        this.gestionPagos = new GestionPagos();
    }
//Puntero this que hace referencia asi mismo, gestionclienes= new gestion clientes
    //Vista Menu reportes
    public void mostrar() {
        int opcion = 0;
        do {
            System.out.println("\n--- REPORTES ---");
            System.out.println("1. Listar Reservas");
            System.out.println("2. Listar Pagos");
            System.out.println("3. Volver");
            System.out.print("Seleccione: ");
         //OPCIONES   
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        listarReservas();
                        break;
                    case 2:
                        listarPagos();
                        break;
                    case 3:
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número.");
            }
        } while (opcion != 3);
    }
//Array mantiene los datos almacenados en la var.reservas y usa la funcion de la clase gestionR para leer
    private void listarReservas() {
        System.out.println("\n[Listado de Reservas]");
        try {
            List<Reserva> reservas = gestionReservas.leer();
            if (reservas.isEmpty()) {
                System.out.println("No hay reservas registradas.");
            } else {
                System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s\n", "ID", "Cliente", "Paquete", "Pers.", "Monto",
                        "Estado");
                System.out.println("------------------------------------------------------------------");
                for (Reserva r : reservas) {
                    System.out.printf("%-10s %-10s %-10s %-10d S/%-9.2f %-10s\n",
                            r.getIdReserva(), r.getDniCliente(), r.getCodigoPaquete(),
                            r.getCantidadPersonas(), r.getMontoTotal(), r.getEstado());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer reservas: " + e.getMessage());
        }
    }

    private void listarPagos() {
        System.out.println("\n[Listado de Pagos]");
        try {
            List<Pago> pagos = gestionPagos.leer();
            if (pagos.isEmpty()) {
                System.out.println("No hay pagos registrados.");
            } else {
                System.out.printf("%-10s %-10s %-12s %-10s %-10s\n", "ID Pago", "ID Res.", "Fecha", "Monto", "Método");
                System.out.println("-----------------------------------------------------------");
                for (Pago p : pagos) {
                    System.out.printf("%-10s %-10s %-12s S/%-9.2f %-10s\n",
                            p.getIdPago(), p.getIdReserva(), p.getFecha(),
                            p.getMonto(), p.getMetodoPago());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer pagos: " + e.getMessage());
        }
    }
}
