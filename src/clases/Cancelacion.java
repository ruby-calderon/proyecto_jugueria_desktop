package clases;

public class Cancelacion {

    private int numCancelacion;
    private int numPedido;
    private String motivo;
    private String fecha;
    private String hora;

    public Cancelacion() {
    }

    public Cancelacion(int numCancelacion, int numPedido, String motivo, String fecha, String hora) {
        this.numCancelacion = numCancelacion;
        this.numPedido = numPedido;
        this.motivo = motivo;
        this.fecha = fecha;
        this.hora = hora;
    }

    public int getNumCancelacion() {
        return numCancelacion;
    }

    public void setNumCancelacion(int numCancelacion) {
        this.numCancelacion = numCancelacion;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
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

    @Override
    public String toString() {
        return "Cancelacion [numCancelacion=" + numCancelacion
                + ", numPedido=" + numPedido
                + ", motivo=" + motivo
                + ", fecha=" + fecha
                + ", hora=" + hora + "]";
    }
}
