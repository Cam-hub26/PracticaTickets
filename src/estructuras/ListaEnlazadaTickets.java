package estructuras;

import model.Ticket;

    public class ListaEnlazadaTickets {

        private NodoTicket primerNodo;

        public ListaEnlazadaTickets() {
            primerNodo = null;
        }

        public boolean estaVacia() {
            return primerNodo == null;
        }

        public void insertarFinal(Ticket ticket) {

            NodoTicket nuevo = new NodoTicket(ticket);

            if (estaVacia()) {

                primerNodo = nuevo;
                return;
            }

            NodoTicket actual = primerNodo;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }

        public Ticket buscarPorId(int id) {

            NodoTicket actual = primerNodo;

            while (actual != null) {

                if (actual.getTicket().getId() == id) {
                    return actual.getTicket();
                }

                actual = actual.getSiguiente();
            }

            return null;
        }

        public Ticket eliminar(int id) {

            if (estaVacia()) {
                return null;
            }

            if (primerNodo.getTicket().getId() == id) {

                Ticket eliminado = primerNodo.getTicket();
                primerNodo = primerNodo.getSiguiente();

                return eliminado;
            }

            NodoTicket actual = primerNodo;

            while (actual.getSiguiente() != null &&
                    actual.getSiguiente().getTicket().getId() != id) {

                actual = actual.getSiguiente();
            }

            if (actual.getSiguiente() == null) {
                return null;
            }

            Ticket eliminado = actual.getSiguiente().getTicket();

            actual.setSiguiente(
                    actual.getSiguiente().getSiguiente()
            );

            return eliminado;
        }

        public void mostrarLista() {

            if (estaVacia()) {

                System.out.println("No hay tickets resueltos.");
                return;
            }

            NodoTicket actual = primerNodo;

            while (actual != null) {

                System.out.println(actual.getTicket());
                System.out.println("------------------------");

                actual = actual.getSiguiente();
            }
        }
    }

