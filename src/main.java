import sistema.SistemaTickets;

import java.util.InputMismatchException;
import java.util.Scanner;

    class Main {

        private static final Scanner scanner =
                new Scanner(System.in);

        public static void main(String[] args) {

            SistemaTickets sistema =
                    new SistemaTickets();

            int opcionPrincipal = -1;

            while (opcionPrincipal != 0) {

                try {

                    System.out.println("\n==============================");
                    System.out.println(" SISTEMA DE GESTIÓN DE TICKETS");
                    System.out.println("==============================");
                    System.out.println("1. Menú Usuario");
                    System.out.println("2. Menú Administrador");
                    System.out.println("0. Salir");
                    System.out.print("Opción: ");

                    opcionPrincipal = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcionPrincipal) {

                        case 1:
                            menuUsuario(sistema);
                            break;

                        case 2:
                            menuAdministrador(sistema);
                            break;

                        case 0:
                            System.out.println(
                                    "Programa finalizado."
                            );
                            break;

                        default:
                            System.out.println(
                                    "Opción inválida."
                            );
                    }

                } catch (InputMismatchException e) {

                    System.out.println(
                            "Debe ingresar un número."
                    );

                    scanner.nextLine();
                }
            }
        }

        private static void menuUsuario(
                SistemaTickets sistema) {

            int opcion = -1;

            while (opcion != 0) {

                try {

                    System.out.println("\n------ MENÚ USUARIO ------");
                    System.out.println("1. Crear Ticket");
                    System.out.println("2. Buscar Ticket Resuelto");
                    System.out.println("0. Volver");
                    System.out.print("Opción: ");

                    opcion = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcion) {

                        case 1:

                            System.out.print(
                                    "Nombre completo: "
                            );

                            String nombre =
                                    scanner.nextLine();

                            System.out.print(
                                    "Descripción: "
                            );

                            String descripcion =
                                    scanner.nextLine();

                            if (nombre.isBlank()
                                    || descripcion.isBlank()) {

                                System.out.println(
                                        "Los datos no pueden estar vacíos."
                                );

                                break;
                            }

                            sistema.crearTicket(
                                    descripcion,
                                    nombre
                            );

                            break;

                        case 2:

                            System.out.print(
                                    "ID del ticket: "
                            );

                            int id =
                                    scanner.nextInt();

                            sistema.buscarTicketResuelto(id);

                            break;

                        case 0:
                            break;

                        default:
                            System.out.println(
                                    "Opción inválida."
                            );
                    }

                } catch (InputMismatchException e) {

                    System.out.println(
                            "Entrada inválida."
                    );

                    scanner.nextLine();
                }
            }
        }

        private static void menuAdministrador(
                SistemaTickets sistema) {

            int opcion = -1;

            while (opcion != 0) {

                try {

                    System.out.println(
                            "\n---- MENÚ ADMINISTRADOR ----"
                    );

                    System.out.println(
                            "1. Ver ticket al frente"
                    );

                    System.out.println(
                            "2. Resolver ticket al frente"
                    );

                    System.out.println(
                            "3. Mostrar tickets pendientes"
                    );

                    System.out.println(
                            "4. Mostrar tickets resueltos"
                    );

                    System.out.println(
                            "0. Volver"
                    );

                    System.out.print(
                            "Opción: "
                    );

                    opcion = scanner.nextInt();

                    switch (opcion) {

                        case 1:
                            sistema.verTicketFrente();
                            break;

                        case 2:
                            sistema.resolverTicketFrente();
                            break;

                        case 3:
                            sistema.mostrarTicketsPendientes();
                            break;

                        case 4:
                            sistema.mostrarTicketsResueltos();
                            break;

                        case 0:
                            break;

                        default:
                            System.out.println(
                                    "Opción inválida."
                            );
                    }

                } catch (InputMismatchException e) {

                    System.out.println(
                            "Debe ingresar un número."
                    );

                    scanner.nextLine();
                }
            }
        }
    }


