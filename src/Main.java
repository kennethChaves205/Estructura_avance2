
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Tienda tienda = new Tienda();

        int opcion;

        do {

            System.out.println("\n==== MENU TIENDA ====");
            System.out.println("1. Agregar producto al inventario");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Agregar cliente a la cola");
            System.out.println("4. Atender siguiente cliente");
            System.out.println("0. Salir");

            System.out.print("Seleccione opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Nombre producto: ");
                    String nombre = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    System.out.print("Fecha vencimiento: ");
                    String fecha = sc.nextLine();

                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();

                    Producto p = new Producto(
                            nombre,
                            precio,
                            categoria,
                            fecha,
                            cantidad
                    );

                    tienda.getInventario().insertar(p);

                    System.out.println("Producto agregado al inventario");

                    break;

                case 2:

                    System.out.println("\nInventario de productos:");
                    tienda.getInventario().mostrarInventario();

                    break;

                case 3:

                    System.out.print("Nombre del cliente: ");
                    String nombreCliente = sc.nextLine();

                    System.out.print("Prioridad (1-3): ");
                    int prioridad = sc.nextInt();
                    sc.nextLine();

                    Cliente cliente = new Cliente(nombreCliente, prioridad);

                    String continuar;

                    do {

                        System.out.print("Producto para carrito: ");
                        String nombreProducto = sc.nextLine();

                        Producto prod = tienda.getInventario().buscar(nombreProducto);

                        if (prod != null) {

                            cliente.getCarrito().insertarFinal(prod);

                            System.out.println("Producto agregado al carrito");

                        } else {

                            System.out.println("Producto no encontrado");
                        }

                        System.out.print("Agregar otro producto? (s/n): ");
                        continuar = sc.nextLine();

                    } while (continuar.equalsIgnoreCase("s"));

                    tienda.getColaClientes().insertar(cliente);

                    System.out.println("Cliente agregado a la cola");

                    break;

                case 4:

                    Cliente siguiente = tienda.getColaClientes().atender();

                    if (siguiente == null) {

                        System.out.println("No hay clientes en la cola");
                        break;
                    }

                    System.out.println("\nAtendiendo cliente: " + siguiente.getNombre());
                    System.out.println("Prioridad: " + siguiente.getPrioridad());

                    System.out.println("\nCarrito:");

                    siguiente.getCarrito().mostrarLista();

                    System.out.println("\nFactura:");
                    siguiente.getCarrito().imprimirReporteCostos();

                    break;

                case 0:

                    System.out.println("Saliendo del sistema");

                    break;

                default:

                    System.out.println("Opcion invalida");

            }

        } while (opcion != 0);

        sc.close();
    }
}

