package com.travelgod.vista;

import java.util.Scanner;

import com.travelgod.DAO.GestionUsuarios;

/**
 * Menú Principal del sistema.
 */
public class MenuPrincipal {

    private Scanner scanner;
    private GestionUsuarios gestionUsuarios;
    private MenuMantenimiento menuMantenimiento;
    private MenuProcesos menuProcesos;
    private MenuReportes menuReportes;

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.gestionUsuarios = new GestionUsuarios();
        this.menuMantenimiento = new MenuMantenimiento();
        this.menuProcesos = new MenuProcesos();
        this.menuReportes = new MenuReportes();
    }

    public void iniciar() {
        System.out.println("========================================");
        System.out.println("      BIENVENIDO A TRAVELGOD");
        System.out.println("========================================");

        if (login()) {
            mostrarMenu();
        } else {
            System.out.println("Credenciales incorrectas. Saliendo...");
        }
    }

    private boolean login() {
        System.out.print("Usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();

        return gestionUsuarios.validarLogin(usuario, contrasena);
    }

    private void mostrarMenu() {
        int opcion = 0;
        do {
            System.out.println("\n========================================");
            System.out.println("           MENÚ PRINCIPAL");
            System.out.println("========================================");
            System.out.println("1. Mantenimientos");
            System.out.println("2. Procesos");
            System.out.println("3. Reportes");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                String input = scanner.nextLine();
                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1:
                        menuMantenimiento.mostrar();
                        break;
                    case 2:
                        menuProcesos.mostrar();
                        break;
                    case 3:
                        menuReportes.mostrar();
                        // System.out.println("Reportes - En construcción");
                        break;
                    case 4:
                        System.out.println("Gracias por usar TravelGod.");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        } while (opcion != 4);
    }
}
