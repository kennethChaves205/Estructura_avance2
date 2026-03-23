public class ColaClientes {

    private NodoCliente frente;

    public ColaClientes() {
        frente = null;
    }

    public void insertar(Cliente cliente) {

        NodoCliente nuevo = new NodoCliente(cliente);

        if (frente == null || cliente.getPrioridad() > frente.cliente.getPrioridad()) {

            nuevo.siguiente = frente;
            frente = nuevo;
            return;
        }

        NodoCliente actual = frente;

        while (actual.siguiente != null &&
                actual.siguiente.cliente.getPrioridad() >= cliente.getPrioridad()) {

            actual = actual.siguiente;
        }

        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    public Cliente atender() {

        if (frente == null) {
            return null;
        }

        Cliente cliente = frente.cliente;

        frente = frente.siguiente;

        return cliente;
    }

    public boolean estaVacia() {
        return frente == null;
    }
}