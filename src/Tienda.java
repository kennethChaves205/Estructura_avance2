public class Tienda {

    private ArbolProductos inventario;
    private ColaClientes colaClientes;

    public Tienda() {
        inventario = new ArbolProductos();
        colaClientes = new ColaClientes();
    }

    public ArbolProductos getInventario() {
        return inventario;
    }

    public ColaClientes getColaClientes() {
        return colaClientes;
    }
}