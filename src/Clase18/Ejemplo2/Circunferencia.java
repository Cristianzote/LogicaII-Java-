package Clase18.Ejemplo2;

public class Circunferencia {
    private Punto centro;
    private double radio;

    public Circunferencia(double radio) {
        this.radio = radio;
    }
    
    public void setCentro(Punto p){
        centro=p;
    }
    
    public double calcularArea(){
        return Math.PI*Math.pow(radio, 2);
    }
    
    @Override
    public String toString(){
        return "X: "+centro.getX()+"\nY: "+centro.getY()+"\nRadio: "+radio+"\nArea: "+this.calcularArea();
    }
}
