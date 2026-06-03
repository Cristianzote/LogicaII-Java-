package Clase19.ActivividadIndependiente9;
import java.util.ArrayList;

public class Aparato {
    String codigo;
    double precio;
    int cantidadComponentes;
    ArrayList<Componente> c;
    

    public Aparato(String codigo, double precio, int cantidadComponentes) {
        this.codigo = codigo;
        this.precio = precio;
        this.cantidadComponentes = cantidadComponentes;
        c = new ArrayList<Componente>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadComponentes() {
        return cantidadComponentes;
    }

    public void setCantidadComponentes(int cantidadComponentes) {
        this.cantidadComponentes = cantidadComponentes;
    }
    
    public int calcularCantidadComponentes(){
        return c.size();
    }
    
    public double calcularPrecio(){
        double sum=0;
        for(Componente com: c){
            sum += com.getPrecio();
        }
        return sum*1.2;
    }
    
    @Override
    public String toString(){
        String msg="Aparato:\nCodigo: "+codigo+"\nPrecio: "+precio+
                "\nCantidad de componentes: "+cantidadComponentes+"\nComponentes: ";
        for(int i=0;i<c.size();i++){
            msg+="\n\nAparato "+(i+1)+":\nCodigo: "+c.get(i).getCodigo()+"\nNombre: "+
                    c.get(i).getNombre()+"\nPrecio: $"+c.get(i).getPrecio();
        }
        return msg;
    }
}
