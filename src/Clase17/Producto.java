package Clase17;

public abstract class Producto {
    protected int precio;
    public Producto(int p){
        this.precio=p;
    }
    public int getPrecio(){
        return this.precio;
    }
    public abstract String getName();
    
    public static void main(String args[]){
        Banana b = new Banana();
        System.out.println(b.getName());
        //Producto p = new Producto(1);
    }
}
