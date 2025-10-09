package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class Tienda {
    private String nombre;
    private String nit;
    private String direccion;
    private List<Factura> listaFacturas;
    private List<Producto> listaProductos;
    private List<Cliente> listaClientes;

    public Tienda(String nombre,  String nit, String direccion) {
        if( nombre.isBlank() || nit.isBlank() || direccion.isBlank()) {
            throw new IllegalArgumentException("Datos invalidos, por favor no sea asi de bruto");
        }
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.listaFacturas = new LinkedList<>();
        this.listaProductos = new LinkedList<>();
        this.listaClientes = new LinkedList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(LinkedList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(LinkedList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public List<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(LinkedList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    //CRUD Cliente.
    public Optional<Cliente> buscarCliente(String cedula) {
        return listaClientes.stream().filter(c -> c.getCedula().equals(cedula)).findFirst();
    }
    public String añadirCliente(Cliente cliente) {
        Optional<Cliente> encontrado = buscarCliente(cliente.getCedula());
        if(encontrado.isPresent())  return "El cliente ya se encuentra registrado";
        listaClientes.add(cliente);
        return "El cliente ha sido añadido exitosamente";
    }
    public String eliminarCliente(String cedula) {
        Optional<Cliente> encontrado = buscarCliente(cedula);
        if(encontrado.isEmpty()) return "El cliente no ha sido encontrado";
        listaClientes.remove(encontrado.get());
        return "El cliente fue eliminado exitosamente";
    }
    //Actualizar cliente frecuente
    public String actualizarCliente(ClienteFrecuente cliente,String nombre, String cedula, String direccion,
                                    int puntosFidelidad ) {
        if(cliente == null) return "Seleccione un cliente valido para actualizar sus datos";
        if(nombre != null) cliente.setNombre(nombre);
        if(cedula != null) cliente.setCedula(cedula);
        if(direccion != null) cliente.setDireccion(direccion);
        if( puntosFidelidad > 0) cliente.setPuntosFidelidad(puntosFidelidad);
        return "El cliente ha sido actualizado exitosamente";
    }
    //Actualizar cliente corporativo
    public String actualizarCliente(ClienteCorporativo cliente,String nombre, String cedula, String direccion, String nit, double descuento) {
        if(cliente == null) return "Seleccione un cliente valido para actualizar sus datos";
        if(nombre != null) cliente.setNombre(nombre);
        if(cedula != null) cliente.setCedula(cedula);
        if(direccion != null) cliente.setDireccion(direccion);
        if(nit != null) cliente.setNit(direccion);
        if( descuento < 1 && descuento > 0) cliente.setDescuento(descuento);
        return "El cliente ha sido actualizado exitosamente";
    }
    //CRUD Producto
    public Optional<Producto> buscarProducto(String codigo) {
        return listaProductos.stream().filter(p -> p.getCodigo().equals(codigo)).findFirst();
    }
    public String agregarProducto(Producto producto){
        Optional<Producto> encontrado = buscarProducto(producto.getCodigo());
        if(encontrado.isPresent()) return "El producto ya se encuentra registrado";
        listaProductos.add(producto);
        return "El producto ha sido añadido exitosamente";
    }
    public String eliminarProducto(String codigo) {
        Optional<Producto> encontrado = buscarProducto(codigo);
        if(encontrado.isEmpty()) return "El producto no ha sido encontrado";
        listaProductos.remove(encontrado.get());
        return "El producto ha sido eliminado exitosamente";
    }
    public String actualizarProducto(ProductoAlimenticio producto, String codigo, String nombre, double precio, LocalDate fechaVencimiento) {
        if(producto == null) return "Seleccione un producto valido para actualizar sus datos";
        if(codigo != null)  producto.setCodigo(codigo);
        if(nombre != null) producto.setNombre(nombre);
        if(precio > 0) producto.setPrecio(precio);
        if( fechaVencimiento != null ) producto.setFechaVencimiento(fechaVencimiento);
        return "El producto ha sido actualizado exitosamente";
    }
    public String actualizarProducto(ProductoElectrodomestico producto, String codigo, String nombre, double precio, int garantia) {
        if(producto == null) return "Seleccione un producto valido para actualizar sus datos";
        if(codigo != null)  producto.setCodigo(codigo);
        if(nombre != null) producto.setNombre(nombre);
        if(precio > 0) producto.setPrecio(precio);
        producto.setGarantia(garantia);
        return "El producto ha sido actualizado exitosamente";
    }
    //CRUD Factura
    public Optional<Factura> buscarFactura(String numero) {
        return listaFacturas.stream().filter(f -> f.getNumero().equals(numero)).findFirst();
    }
    public String agregarFactura(Factura factura) {
        Optional<Factura> encontrado = buscarFactura(factura.getNumero());
        if(encontrado.isPresent()) return "La factura ya se encuentra registrada";
        listaFacturas.add(factura);
        return "La factura ha sido añadida exitosamente";
    }
    public String eliminarFactura(String numero) {
        Optional<Factura> encontrado = buscarFactura(numero);
        if(encontrado.isEmpty()) return "La factura no ha sido encontrada";
        listaFacturas.remove(encontrado.get());
        return "La factura ha sido eliminada exitosamente";
    }
    public String actualizarFactura(Factura factura, String numero, LocalDate fecha, Cliente cliente) {
        if( factura == null) return "Seleccione una factura valida para actualizar sus datos";
        if(numero != null)  factura.setNumero(numero);
        if(fecha != null) factura.setFecha(fecha);
        if(cliente != null) factura.setCliente(cliente);
        return "La factura ha sido añadida exitosamente";
    }
}
