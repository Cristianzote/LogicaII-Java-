package Clases;

public class DetalleCompra {
    private Mueble mueble;
    private int cantidad;


    public DetalleCompra(Mueble mueble, int cantidad) {
        this.mueble = mueble;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return mueble.getPrice() * cantidad;
    }

    public Mueble getMueble() {
        return mueble;
    }

    public int getCantidad() {
        return cantidad;
    }
}
