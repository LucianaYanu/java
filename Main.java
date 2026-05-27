import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        //Agrego dos productos

        Producto cafe = new Producto();

        // Asignar valores
        cafe.nombre = "Martinez";
        cafe.precio = 1500;
        cafe.cantidadEnStock = 10;

        Producto azucar = new Producto ();

        azucar.nombre = "azucar";
        azucar.precio = 2000;
        azucar.cantidadEnStock = 40;

        // Llamo al método
        cafe.mostrarInfo();
        System.out.println(cafe.calcularDescuento());
        System.out.println (azucar.calcularDescuento());

        // Agrego clientes
        Cliente jorge = new Cliente ("jorge", "hola@gmail.com");
        Cliente raul = new Cliente ("raul", "hola@gmail.com");
        Cliente pablo = new Cliente ("pablo", "hola@gmail.com");
        Cliente amanda = new Cliente ("amanda", "hola@gmail.com");
        Cliente martina = new Cliente ("martina", "hola@gmail.com");
        Cliente carla = new Cliente ("carla", "hola@gmail.com");

        // LLamo al método

        jorge.mostrarInfoCliente();
        raul.mostrarInfoCliente();
        carla.mostrarInfoCliente();

        // Lista de productos
    
        ArrayList<Producto> productos = new ArrayList<>();

          productos.add(cafe);
          productos.add(azucar);

         for (Producto p : productos) {
          p.mostrarInfo();
           }

        //Buscar por id
        int buscarPorID = 2;

         for (Producto p : productos) {

         if (p.ID == buscarPorID) {

        System.out.println("Producto encontrado:");
        p.mostrarInfo();
        }
        }
    
        // Buscar por nombre
        String buscarPorNombre = "azucar";

         for (Producto p : productos) {

         if (p.nombre == buscarPorNombre) {

          System.out.println("Producto encontrado:");
        p.mostrarInfo();
        }
        }

        // Eliminar un producto
        int idEliminar = 1;

         for (Producto p : productos) {

          if (p.ID == idEliminar) {

          productos.remove(p);

         System.out.println("Producto eliminado");
        break;
    }
}
}}



// Clase Producto 
class Producto {
    int cantidadEnStock;
    double precio;
    String nombre;
    int ID;

    public void mostrarInfo() {
        System.out.println("ID:" + ID);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + cantidadEnStock);
    }

    public double calcularDescuento() {
    return precio * 0.9;
    }

    static int contador = 1;
    public Producto() {
        ID = contador;
        contador++;
    }
}

// Clase cliente
class Cliente {
    String email;
    String nombre;

    public Cliente (String nombre, String email) {
    this.nombre = nombre;
    this.email = email; 
}

    public void mostrarInfoCliente() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Email: " + email);
}
}