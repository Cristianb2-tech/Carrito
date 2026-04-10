package com.sena;
import java.util.ArrayList;
public class Carrito {
    
    //Atributos lista de productos
    private ArrayList<Producto> productos;

    //Constructor de la clase Carrito
    public Carrito() {
       productos = new ArrayList<Producto>();//[]
    }

    //Método para agregar un producto al carrito
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
    
    //CALCULAR EL TOTAL DEL CARRITO
    public double calcularTotal() {
        double total = 0.0;
        for (Producto producto : productos) {
            total += producto.getPrecio() * producto.getCantidad();
        }
        return total;
    }

    //LISTAR LOS PRODUCTOS DEL CARRITO
    public void listarProductos() {
        System.out.println("Productos en el carrito:");
        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }
}
