package Clase17.ActividadIndependiente7.Ejercicio3;

public class Electrodomestico {
    protected String codigo;
    protected double precioBase;
    protected String color;

    public Electrodomestico() {
    }

    public Electrodomestico(String codigo, double precioBase, String color) {
        this.codigo = codigo;
        this.precioBase = precioBase;
        this.color = color;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    @Override
    public String toString(){
        return "Codigo: "+codigo+"\nPrecio base: $"+precioBase+"\nColor: "+color;    
    }
    
    public double precioFinal(){
        if(color.equals("Blanco")){
            return precioBase*1.1;
        }else{
            return precioBase;
        }
    }
}
