package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Factura {
    private String numero;
    private LocalDate fecha;
    private Cliente cliente;
    private List<DetallesFactura> listaDetallesFactura;
    private double total;

    public Factura(String numero, LocalDate fecha, Cliente cliente, List<DetallesFactura> listaDetallesFactura) {
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
        this.listaDetallesFactura = listaDetallesFactura;
        this.total = calcularTotal();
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

    public List<DetallesFactura> getListaDetallesFactura() {
        return listaDetallesFactura;
    }

    public void setListaDetallesFactura(ArrayList<DetallesFactura> listaDetallesFactura) {
        this.listaDetallesFactura = listaDetallesFactura;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double calcularTotal() {
        double total = listaDetallesFactura.stream().mapToDouble(DetallesFactura::getSubtotal).sum();
        total -= cliente.calcularDescuento(total);
        return total;
    }

    @Override
    public String toString() {
        String mensaje =  "\t---Factura---\n" +
                "\nNumero: " + numero +
                "\nFecha:" + fecha +
                "\nCliente:" + cliente.getNombre() +
                "\n\n\tDetalles: \n\n";
        StringBuilder resultado = new StringBuilder(mensaje);
        for (DetallesFactura aux : listaDetallesFactura) {
            String s =
                    "Cantidad:"+aux.getCantidad()+"\tProducto:"+aux.getProducto().getNombre()+"\tSubtotal:"+aux.getSubtotal();
            resultado.append(s).append("\n");
        }
        resultado.append("\n\nTotal: ").append(total).append("\n");
        return resultado.toString();
    }
}
