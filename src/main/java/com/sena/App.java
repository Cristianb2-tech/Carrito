package com.sena;
public class App 
{
    public static void main( String[] args )
    {
        //creear los productos
        Producto producto1 = new Producto("Laptop", 1200.00, 1);    
        Producto producto2 = new Producto("Smartphone", 800.00, 2);
        Producto producto3 = new Producto("Auriculares", 150.00, 3);
        Producto producto4 = new Producto("Teclado", 100.00, 1);
        //crear el carrito
        Carrito carrito = new Carrito();

        //agregar los productos al carrito
        carrito.agregarProducto(producto1);
        carrito.agregarProducto(producto2);
        carrito.agregarProducto(producto3);
        carrito.agregarProducto(producto4);
        //listar los productos del carrito
        carrito.listarProductos();
        
        //calcular el total del carrito
        double total = carrito.calcularTotal();
        System.out.println("Total del carrito: $" + total);

        //modificar la cantidad y precio de un producto
        producto2.setCantidad(3);
        producto2.setPrecio(750.00);
        
        //Vender un producto
        producto3.setCantidad(1); // Simula la venta de los auriculares
        System.out.println("Producto vendido: " + producto3.getNombre() + ", Cantidad vendida: 1");
        //validar error al vennder mas de lo disponible
        try {
            producto3.setCantidad(10); // Intentar vender más de lo disponible
            System.out.println("Producto vendido: " + producto3.getNombre() + ", Cantidad vendida: 5");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
}