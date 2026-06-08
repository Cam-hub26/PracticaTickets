package sistema;

import estructuras.ColaPrioridadTickets;
import estructuras.ListaEnlazadaTickets;
import model.Ticket;

    public class SistemaTickets {

        private ColaPrioridadTickets ticketsPendientes;
        private ListaEnlazadaTickets ticketsResueltos;

        public SistemaTickets() {

            ticketsPendientes = new ColaPrioridadTickets();
            ticketsResueltos = new ListaEnlazadaTickets();
        }

        public void crearTicket(String descripcion,
                                String nombreCompleto) {

            Ticket ticket = new Ticket(
                    descripcion,
                    nombreCompleto
            );

            ticketsPendientes.insertar(ticket);

            System.out.println(
                    "\nTicket creado correctamente."
            );

            System.out.println(
                    "ID asignado: " + ticket.getId()
            );
        }

        public void verTicketFrente() {

            Ticket ticket =
                    ticketsPendientes.verFrente();

            if (ticket == null) {

                System.out.println(
                        "No hay tickets pendientes."
                );

                return;
            }

            System.out.println(
                    "\nTicket al frente:"
            );

            System.out.println(ticket);
        }

        public void resolverTicketFrente() {

            Ticket ticket =
                    ticketsPendientes.remover();

            if (ticket == null) {

                System.out.println(
                        "No hay tickets pendientes."
                );

                return;
            }

            ticket.resolverTicket();

            ticketsResueltos.insertarFinal(ticket);

            System.out.println(
                    "\nTicket resuelto correctamente."
            );

            System.out.println(
                    "ID: " + ticket.getId()
            );
        }

        public void buscarTicketResuelto(int id) {

            Ticket ticket =
                    ticketsResueltos.buscarPorId(id);

            if (ticket == null) {

                System.out.println(
                        "El ticket no se encuentra "
                                + "en la lista de resueltos."
                );

                System.out.println(
                        "El ticket probablemente "
                                + "sigue pendiente."
                );

                return;
            }

            System.out.println(
                    "\nTicket encontrado:"
            );

            System.out.println(ticket);
        }

        public void mostrarTicketsResueltos() {
            ticketsResueltos.mostrarLista();
        }

        public void mostrarTicketsPendientes() {
            ticketsPendientes.mostrarCola();
        }
    }

