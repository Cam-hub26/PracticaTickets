package estructuras;

import model.Ticket;

    public class ColaPrioridadTickets {

        private NodoTicket frente;

        public ColaPrioridadTickets() {
            frente = null;
        }

        public boolean estaVacia() {
            return frente == null;
        }

        /**
         * El ticket más antiguo queda al frente.
         */
        public void insertar(Ticket ticket) {

            NodoTicket nuevo = new NodoTicket(ticket);

            if (frente == null) {
                frente = nuevo;
                return;
            }

            if (ticket.getFechaCreacion()
                    .isBefore(frente.getTicket().getFechaCreacion())) {

                nuevo.setSiguiente(frente);
                frente = nuevo;
                return;
            }

            NodoTicket actual = frente;

            while (actual.getSiguiente() != null &&
                    actual.getSiguiente()
                            .getTicket()
                            .getFechaCreacion()
                            .isBefore(ticket.getFechaCreacion())) {

                actual = actual.getSiguiente();
            }

            nuevo.setSiguiente(actual.getSiguiente());
            actual.setSiguiente(nuevo);
        }

        public Ticket verFrente() {

            if (estaVacia()) {
                return null;
            }

            return frente.getTicket();
        }

        public Ticket remover() {

            if (estaVacia()) {
                return null;
            }

            Ticket ticket = frente.getTicket();
            frente = frente.getSiguiente();

            return ticket;
        }

        public void mostrarCola() {

            if (estaVacia()) {

                System.out.println("No hay tickets pendientes.");
                return;
            }

            NodoTicket actual = frente;

            while (actual != null) {

                System.out.println(actual.getTicket());
                System.out.println("------------------------");

                actual = actual.getSiguiente();
            }
        }
    }

