package clases;

public class ItemPedido {

    private int codProducto;
    private int cantidad;
    private double subtotal;

    public ItemPedido() {
    }

    public ItemPedido(int codProducto, int cantidad, double subtotal) {
        this.codProducto = codProducto;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public int getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(int codProducto) {
        this.codProducto = codProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public String toString() {
        return "ItemPedido [codProducto=" + codProducto
                + ", cantidad=" + cantidad
                + ", subtotal=" + subtotal + "]";
    }
}
