package model;

import java.util.ArrayList;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private ArrayList<DetallesFactura> listaDetallesFactura;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.listaDetallesFactura = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public ArrayList<DetallesFactura> getListaDetallesFactura() {
        return listaDetallesFactura;
    }

    public void setListaDetallesFactura(ArrayList<DetallesFactura> listaDetallesFactura) {
        this.listaDetallesFactura = listaDetallesFactura;
    }
}
