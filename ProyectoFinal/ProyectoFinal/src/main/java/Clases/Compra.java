package Clases;
import java.time.LocalDate;
import java.util.ArrayList;

public class Compra {
    private LocalDate fecha;
    private Cliente cliente;
    private ArrayList<DetalleCompra> detalles;
    private double total;
    private double descuento;
    private double valorPagar;

    public Compra(Cliente cliente) {
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }

    public void agregarDetalle(DetalleCompra d) {
        detalles.add(d);
    }
    
    public void agregarDescuento(){
        if (cliente.getNacimiento().getMonth() == LocalDate.now().getMonth()){
            this.descuento = total*0.1;
        }else{
            this.descuento = 0;
        }
    }

    public boolean procesarCompra() {

        for (DetalleCompra d : detalles) {
            if (!d.getMueble().hayStock(d.getCantidad())) {
                return false;
            }
        }
        
        total = 0;
        agregarDescuento();
        for (DetalleCompra d : detalles) {
            total += d.calcularSubtotal();
        }

        valorPagar = total - descuento;

        for (DetalleCompra d : detalles) {
            d.getMueble().reducirStock(d.getCantidad());
        }

        return true;
    }

    public double getValorPagar() {
        return valorPagar;
    }
}
