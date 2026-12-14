package cl.duoc.tallermecanico.model;

public class DetalleOrden {
    private int idDetalle;
    private int idOrden;

    public DetalleOrden(int idOrden, int idServicio, int cantidad, double precioAplicado) {
        this.idOrden = idOrden;
        this.idServicio = idServicio;
        this.cantidad = cantidad;
        this.precioAplicado = precioAplicado;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioAplicado() {
        return precioAplicado;
    }

    public void setPrecioAplicado(double precioAplicado) {
        this.precioAplicado = precioAplicado;
    }

    private int idServicio;
    private int cantidad;
    private double precioAplicado;
}
