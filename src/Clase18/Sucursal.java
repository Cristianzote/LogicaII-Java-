package Clase18;
import java.util.ArrayList;

public class Sucursal {
    private int id;
    private String Nombre;
    private Vendedor[] v;
    private Sucursal s;

    public Sucursal(int id, String Nombre) {
        this.id = id;
        this.Nombre = Nombre;
    }

    public void setVendedor(Vendedor v, int pos){
        this.v[pos]=v;
    }
    
    public Vendedor getVendedor(int pos){
        return v[pos];
    }
    
}
