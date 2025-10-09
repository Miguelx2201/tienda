package app;

import model.*;

import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main(String[] args) {
        //Creacion de tienda
        Tienda tienda = new Tienda("MercaYa", "123456", "Calle 21 N.45-12");
        //Creacion de clientes
        Cliente cliente1 = new ClienteFrecuente("Miguel", "1091885531", "Calle 29", 5);
        Cliente cliente2 = new ClienteCorporativo("SmartFit", "1122334455", "Veranera Plaza", "1", 0.1);
        //Creacion de productos
        Producto producto1 = new ProductoAlimenticio("1", "Queso Cuajada", 10000, LocalDate.of(2025, 10, 15));
        Producto producto2 = new ProductoElectrodomestico("2", "AirFryer", 180000, 12);
        Producto producto3 = new ProductoAlimenticio("3", "Huevo", 700, LocalDate.of(2025, 10 , 16));
        Producto producto4 = new ProductoAlimenticio("4", "Tomate", 500,  LocalDate.of(2025, 10 , 16));
        //Agregar clientes.
        System.out.println(tienda.agregarCliente(cliente1));
        System.out.println(tienda.agregarCliente(cliente2));
        //Verificar no sea posible agregar clientes repetidos
        System.out.println(tienda.agregarCliente(cliente1));
        System.out.println(tienda.agregarCliente(cliente2));
        //Agregar productos
        System.out.println(tienda.agregarProducto(producto1));
        System.out.println(tienda.agregarProducto(producto2));
        System.out.println(tienda.agregarProducto(producto3));
        System.out.println(tienda.agregarProducto(producto4));
        //Verificar que no sea posible agregar productos repetidos
        System.out.println(tienda.agregarProducto(producto1));
        System.out.println(tienda.agregarProducto(producto2));
        //Generar detalles de factura.
        DetallesFactura detalles1 = new DetallesFactura(2, producto1);
        DetallesFactura detalles2 = new DetallesFactura(1, producto2);
        DetallesFactura detalles3 = new DetallesFactura(10, producto3);
        DetallesFactura detalles4 = new DetallesFactura(5, producto4);
        List<DetallesFactura> listaDetalles = List.of(detalles1, detalles2, detalles3, detalles4);
        //Crear factura
        Factura factura1 = new Factura("1", LocalDate.of(2025,10,8), cliente1,  listaDetalles);
        Factura factura2 = new Factura("2", LocalDate.of(2025,10,8), cliente2, listaDetalles);
        //Imprimir factura 1
        System.out.println(factura1);
        //Imprimir factura 2
        System.out.println(factura2);
    }
}
