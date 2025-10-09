package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Factura {
    private String numero;
    private LocalDate fecha;
    private Cliente cliente;
    private ArrayList<DetallesFactura> listaDetallesFactura;

    public Factura(String numero, LocalDate fecha, Cliente cliente) {
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
        this.listaDetallesFactura = new ArrayList<>();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<DetallesFactura> getListaDetallesFactura() {
        return listaDetallesFactura;
    }

    public void setListaDetallesFactura(ArrayList<DetallesFactura> listaDetallesFactura) {
        this.listaDetallesFactura = listaDetallesFactura;
    }
    public double calcularTotal() {
        double total = listaDetallesFactura.stream().mapToDouble(DetallesFactura::getSubtotal).sum();
        total -= cliente.calcularDescuento(total);
        return total;
    }
}
