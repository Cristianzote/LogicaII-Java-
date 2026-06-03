package Clase12.ActividadIndependiente6;

public class Circulo {
    private double x, y, radio;

    public Circulo() {
    }

    public Circulo(double x, double y, double radio) {
        this.x = x;
        this.y = y;
        this.radio = radio;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    public double area(){
        return Math.PI*Math.pow(radio, 2);
    }
    
    public double longitudCircunferencia(){
        return 2 * Math.PI * radio;
    }
}
