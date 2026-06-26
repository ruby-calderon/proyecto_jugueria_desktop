package clases;

import java.util.ArrayList;

public class Pedido {

    private int numPedido;
    private int codCliente;
    private ArrayList<ItemPedido> items;
    private double total;
    private String fecha;
    private String hora;
    private int estado;

    public Pedido() {
        this.items = new ArrayList<>();
    }

    public Pedido(int numPedido, int codCliente, ArrayList<ItemPedido> items, double total, String fecha, String hora, int estado) {
        this.numPedido = numPedido;
        this.codCliente = codCliente;
        this.items = items;
        this.total = total;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public int getCodCliente() {
        return codCliente;
    }

    public void setCodCliente(int codCliente) {
        this.codCliente = codCliente;
    }

    public ArrayList<ItemPedido> getItems() {
        return items;
    }

    public void setItems(ArrayList<ItemPedido> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public void agregarItemPedido(ItemPedido item) {
        items.add(item);
        total = total + item.getSubtotal();
    }

    @Override
    public String toString() {
        return "Pedido [numPedido=" + numPedido
                + ", codCliente=" + codCliente
                + ", items=" + items
                + ", total=" + total
                + ", fecha=" + fecha
                + ", hora=" + hora
                + ", estado=" + estado + "]";
    }
}
