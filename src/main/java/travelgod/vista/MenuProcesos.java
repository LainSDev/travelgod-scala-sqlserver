package travelgod.vista;

import travelgod.DAO.GestionClientes;
import travelgod.DAO.GestionPagos;
import travelgod.DAO.GestionPaquetes;
import travelgod.DAO.GestionReservas;
import travelgod.adaptativo.api.ContextoAdaptacion;
import travelgod.adaptativo.api.ResultadoEstrategia;
import travelgod.adaptativo.core.SelectorAdaptativo;
import travelgod.modelo.Cliente;
import travelgod.modelo.Pago;
import travelgod.modelo.Paquete;
import travelgod.modelo.Reserva;
import travelgod.util.Validador;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

/**
 * Menú de Procesos (Reservas, Pagos y Cotización Adaptativa).
 */
public class MenuProcesos {

    private Scanner scanner;
    private GestionReservas gestionReservas;
    private GestionPagos gestionPagos;
    private GestionClientes gestionClientes;
    private GestionPaquetes gestionPaquetes;
    private SelectorAdaptativo selectorAdaptativo;

    public MenuProcesos() {
        this.scanner = new Scanner(System.in);
        this.gestionReservas = new GestionReservas();
        this.gestionPagos = new GestionPagos();
        this.gestionClientes = new GestionClientes();
        this.gestionPaquetes = new GestionPaquetes();
        this.selectorAdaptativo = new SelectorAdaptativo();
    }

    public void mostrar() {
        int opcion = 0;
        do {
            System.out.println("\n--- PROCESOS ---");
            System.out.println("1. Registrar Reserva");
            System.out.println("2. Registrar Pago");
            System.out.println("3. Cotización / Simulación Adaptativa (Java + Scala + Reflection)");
            System.out.println("4. Volver");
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
                        ejecutarSimulacionAdaptativa();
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

    private void registrarReserva() {
        System.out.println("\n[Nueva Reserva]");

        try {
            long inicioMs = System.currentTimeMillis();

            System.out.print("DNI Cliente: ");
            String dni = scanner.nextLine();
            Cliente cliente = gestionClientes.buscar(dni);
            if (cliente == null) {
                System.out.println("Error: Cliente no encontrado.");
                return;
            }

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
            int cantidad = Integer.parseInt(cantStr.trim());
            if (cantidad <= 0) {
                System.out.println("Error: La cantidad debe ser mayor a 0.");
                return;
            }

            if (paquete.getCupoActual() + cantidad > paquete.getCupoMaximo()) {
                System.out.println("Error: No hay cupo suficiente. Cupo disponible: "
                        + (paquete.getCupoMaximo() - paquete.getCupoActual()));
                return;
            }

            long latenciaMs = Math.max(1L, System.currentTimeMillis() - inicioMs);
            double montoBase = paquete.getPrecio() * cantidad;

            ContextoAdaptacion contexto = new ContextoAdaptacion(cantidad, latenciaMs);
            ResultadoEstrategia<Double> resultado = selectorAdaptativo.resolver(contexto, montoBase);
            double montoTotal = resultado.getValor();

            String idReserva = UUID.randomUUID().toString().substring(0, 8);

            Reserva reserva = new Reserva(idReserva, dni, codigoPaquete, cantidad, montoTotal, "Pendiente");
            gestionReservas.crear(reserva);
            gestionPaquetes.actualizarCupo(codigoPaquete, cantidad);

            System.out.println("Reserva registrada con éxito. ID: " + idReserva
                    + " | Subtotal: S/" + montoBase
                    + " | Monto Final: S/" + montoTotal
                    + " | Estrategia: " + resultado.getEstrategiaId());
            System.out.println("Detalle: " + paquete.getNombre() + " - " + paquete.getDestino() + " ("
                    + paquete.getDuracion() + " días)");

        } catch (SQLException e) {
            System.out.println("Error al procesar reserva en base de datos: " + e.getMessage());
        }
    }

    private void ejecutarSimulacionAdaptativa() {
        System.out.println("\n--- COTIZACIÓN / SIMULACIÓN ADAPTATIVA ---");
        System.out.println("1. Ejecutar los 3 escenarios automáticos");
        System.out.println("2. Simular con valores manuales (cantidad de personas y latencia ms)");
        System.out.print("Seleccione: ");

        String opStr = scanner.nextLine();
        if (!Validador.esEntero(opStr)) {
            System.out.println("Error: Ingrese una opción válida.");
            return;
        }
        int subOp = Integer.parseInt(opStr.trim());

        if (subOp == 1) {
            System.out.println("\n[Escenario 1: Operación estándar -> JAVA_SEGURA]");
            selectorAdaptativo.resolver(new ContextoAdaptacion(2, 150L), 500.0);

            System.out.println("\n[Escenario 2: Alta latencia -> JAVA_RAPIDA]");
            selectorAdaptativo.resolver(new ContextoAdaptacion(2, 950L), 500.0);

            System.out.println("\n[Escenario 3: Volumen alto -> SCALA_PRECISA]");
            selectorAdaptativo.resolver(new ContextoAdaptacion(6, 200L), 1000.0);
        } else if (subOp == 2) {
            System.out.print("Monto base (S/): ");
            String montoStr = scanner.nextLine();
            if (!Validador.esNumero(montoStr)) {
                System.out.println("Error: Monto inválido.");
                return;
            }
            double monto = Double.parseDouble(montoStr.trim());

            System.out.print("Cantidad de personas/elementos: ");
            String cantStr = scanner.nextLine();
            if (!Validador.esEntero(cantStr)) {
                System.out.println("Error: Cantidad inválida.");
                return;
            }
            int cantidad = Integer.parseInt(cantStr.trim());

            System.out.print("Latencia simulada (ms): ");
            String latStr = scanner.nextLine();
            if (!Validador.esEntero(latStr)) {
                System.out.println("Error: Latencia inválida.");
                return;
            }
            long latencia = Long.parseLong(latStr.trim());

            ResultadoEstrategia<Double> res = selectorAdaptativo.resolver(
                    new ContextoAdaptacion(cantidad, latencia), monto);
            System.out.println("Monto resultante: S/ " + res.getValor()
                    + " | Estrategia aplicada: " + res.getEstrategiaId());
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private void registrarPago() {
        System.out.println("\n[Nuevo Pago]");

        try {
            System.out.print("DNI Cliente: ");
            String dni = scanner.nextLine();
            Cliente cliente = gestionClientes.buscar(dni);
            if (cliente == null) {
                System.out.println("Error: Cliente no encontrado.");
                return;
            }
            System.out.println("Cliente: " + cliente.getNombres() + " " + cliente.getApellidos());

            System.out.println("\n--- Reservas Pendientes ---");
            List<Reserva> reservas = gestionReservas.leer();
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

            Paquete paq = gestionPaquetes.buscar(reserva.getCodigoPaquete());
            System.out.println("\n--- Detalle del Pago ---");
            if (paq != null) {
                System.out.println("Paquete: " + paq.getNombre() + " - " + paq.getDestino());
            } else {
                System.out.println("Paquete: " + reserva.getCodigoPaquete());
            }
            System.out.println("Monto Total: S/" + reserva.getMontoTotal());

            System.out.print("Monto recibido: ");
            String montoStr = scanner.nextLine();
            if (!Validador.esNumero(montoStr)) {
                System.out.println("Error: Monto inválido.");
                return;
            }
            double monto = Double.parseDouble(montoStr.trim());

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

        } catch (SQLException e) {
            System.out.println("Error al procesar pago en base de datos: " + e.getMessage());
        }
    }
}