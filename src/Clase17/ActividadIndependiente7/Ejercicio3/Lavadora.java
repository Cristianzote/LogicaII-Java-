package Clase17.ActividadIndependiente7.Ejercicio3;

public class Lavadora extends Electrodomestico{
    protected int capacidad;

    public Lavadora() {
    }

    public Lavadora(int capacidad) {
        this.capacidad = capacidad;
    }

    public Lavadora(int capacidad, String codigo, double precioBase, String color) {
        super(codigo, precioBase, color);
        this.capacidad = capacidad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public String toString(){
        return "Codigo: "+codigo+"\nPrecio base: $"+
                precioBase+"\nColor: "+color+
                "Capacidad: "+capacidad;    
    }
    
    @Override
    public double precioFinal(){
        if(capacidad>30){
            return precioBase+500000;
        }else{
            return precioBase;
        }
    }
    
}
