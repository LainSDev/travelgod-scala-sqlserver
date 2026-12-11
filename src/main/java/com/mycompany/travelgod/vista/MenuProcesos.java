package com.travelgod.vista;

import com.travelgod.DAO.GestionClientes;
import com.travelgod.DAO.GestionPagos;
import com.travelgod.DAO.GestionPaquetes;
import com.travelgod.DAO.GestionReservas;
import com.travelgod.modelo.Cliente;
import com.travelgod.modelo.Pago;
import com.travelgod.modelo.Paquete;
import com.travelgod.modelo.Reserva;
import com.travelgod.util.Validador;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

/**
 * Menú de Procesos (Reservas y Pagos).
 */
public class MenuProcesos {

    private Scanner scanner;
    private GestionReservas gestionReservas;
    private GestionPagos gestionPagos;
    private GestionClientes gestionClientes;
    private GestionPaquetes gestionPaquetes;

    public MenuProcesos() {
        this.scanner = new Scanner(System.in);
        this.gestionReservas = new GestionReservas();
        this.gestionPagos = new GestionPagos();
        this.gestionClientes = new GestionClientes();
        this.gestionPaquetes = new GestionPaquetes();
    }

    public void mostrar() {
        int opcion = 0;
        do {
            System.out.println("\n--- PROCESOS ---");
            System.out.println("1. Registrar Reserva");
            System.out.println("2. Registrar Pago");
            System.out.println("3. Volver");
            System.out.print("Seleccione: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        registrarReserva();
                        break;
                    case 2:
                        registrarPago();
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

    private void registrarReserva() {
        System.out.println("\n[Nueva Reserva]");

        try {
            System.out.print("DNI Cliente: ");
            String dni = scanner.nextLine();
            Cliente cliente = gestionClientes.buscar(dni);
            if (cliente == null) {
                System.out.println("Error: Cliente no encontrado.");
                return;
            }

            // Mostrar paquetes disponibles
            System.out.println("\n--- Paquetes Disponibles ---");
            List<Paquete> paquetes = gestionPaquetes.leer();
            for (Paquete p : paquetes) {
                if (p.getCupoActual() < p.getCupoMaximo()) {
                    System.out.println(
                            p.getCodigo() + " - " + p.getNombre() + " (" + p.getDestino() + ") - S/" + p.getPrecio());
                }
            }

            System.out.print("\nCódigo Paquete: ");
            String codigoPaquete = scanner.nextLine();
            Paquete paquete = gestionPaquetes.buscar(codigoPaquete);
            if (paquete == null) {
                System.out.println("Error: Paquete no encontrado.");
                return;
            }

            System.out.print("Cantidad de Personas: ");
            String cantStr = scanner.nextLine();
            if (!Validador.esEntero(cantStr)) {
                System.out.println("Error: Cantidad inválida.");
                return;
            }
            int cantidad = Integer.parseInt(cantStr);

            if (paquete.getCupoActual() + cantidad > paquete.getCupoMaximo()) {
                System.out.println("Error: No hay cupo suficiente. Cupo disponible: "
                        + (paquete.getCupoMaximo() - paquete.getCupoActual()));
                return;
            }

            double montoTotal = paquete.getPrecio() * cantidad;
            String idReserva = UUID.randomUUID().toString().substring(0, 8);

            Reserva reserva = new Reserva(idReserva, dni, codigoPaquete, cantidad, montoTotal, "Pendiente");
            gestionReservas.crear(reserva);
            gestionPaquetes.actualizarCupo(codigoPaquete, cantidad);

            System.out.println("Reserva registrada con éxito. ID: " + idReserva + " | Monto: S/" + montoTotal);
            System.out.println("Detalle: " + paquete.getNombre() + " - " + paquete.getDestino() + " ("
                    + paquete.getDuracion() + " días)");

        } catch (IOException e) {
            System.out.println("Error al procesar reserva: " + e.getMessage());
        }
    }

    private void registrarPago() {
        System.out.println("\n[Nuevo Pago]");

        try {
            // 1. Buscar Cliente
            System.out.print("DNI Cliente: ");
            String dni = scanner.nextLine();
            Cliente cliente = gestionClientes.buscar(dni);
            if (cliente == null) {
                System.out.println("Error: Cliente no encontrado.");
                return;
            }
            System.out.println("Cliente: " + cliente.getNombres() + " " + cliente.getApellidos());

            // 2. Mostrar Reservas Pendientes
            System.out.println("\n--- Reservas Pendientes ---");
            List<Reserva> reservas = gestionReservas.leer(); // Debería filtrar, pero por simplicidad leemos todas
            boolean tienePendientes = false;
            for (Reserva r : reservas) {
                if (r.getDniCliente().equals(dni) && "Pendiente".equalsIgnoreCase(r.getEstado())) {
                    Paquete p = gestionPaquetes.buscar(r.getCodigoPaquete());
                    String nombrePaquete = (p != null) ? p.getNombre() : "Desconocido";
                    System.out.println("ID: " + r.getIdReserva() + " | Paquete: " + nombrePaquete + " | Monto: S/"
                            + r.getMontoTotal());
                    tienePendientes = true;
                }
            }

            if (!tienePendientes) {
                System.out.println("No tiene reservas pendientes de pago.");
                return;
            }

            // 3. Seleccionar Reserva
            System.out.print("\nIngrese ID Reserva a pagar: ");
            String idReserva = scanner.nextLine();
            Reserva reserva = gestionReservas.buscar(idReserva);

            if (reserva == null || !reserva.getDniCliente().equals(dni)) {
                System.out.println("Error: Reserva no válida.");
                return;
            }

            if ("Pagado".equalsIgnoreCase(reserva.getEstado())) {
                System.out.println("Error: La reserva ya está pagada.");
                return;
            }

            // Mostrar detalles completos antes de pagar
            Paquete paq = gestionPaquetes.buscar(reserva.getCodigoPaquete());
            System.out.println("\n--- Detalle del Pago ---");
            System.out.println("Paquete: " + paq.getNombre() + " - " + paq.getDestino());
            System.out.println("Monto Total: S/" + reserva.getMontoTotal());

            System.out.print("Monto recibido: ");
            String montoStr = scanner.nextLine();
            if (!Validador.esNumero(montoStr)) {
                System.out.println("Error: Monto inválido.");
                return;
            }
            double monto = Double.parseDouble(montoStr);

            if (monto < reserva.getMontoTotal()) {
                System.out.println("Error: El monto es insuficiente.");
                return;
            }

            System.out.print("Método de Pago (Efectivo/Tarjeta): ");
            String metodo = scanner.nextLine();

            String idPago = UUID.randomUUID().toString().substring(0, 8);
            String fecha = java.time.LocalDate.now().toString();

            Pago pago = new Pago(idPago, idReserva, fecha, monto, metodo);
            gestionPagos.crear(pago);
            gestionReservas.actualizarEstado(idReserva, "Pagado");

            System.out.println("Pago registrado con éxito. ID Pago: " + idPago);

        } catch (IOException e) {
            System.out.println("Error al procesar pago: " + e.getMessage());
        }
    }
}
