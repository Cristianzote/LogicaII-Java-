package Clase18;
import java.util.ArrayList;

public class Vendedor {
    private int id;
    private String nombre;
    private String apellido;
    private Vendedor[] v;
    private Sucursal s;

    public Vendedor(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }


    public void setVendedor(Vendedor v, int pos){
        this.v[pos]=v;
    }
    
    public Vendedor getVendedor(int pos){
        return v[pos];
    }
    
    public void setSucursal(Sucursal s){
        this.s=s;
    }
    
    @Override
    public String toString(){
        return "ID: "+id+" Nombre: "+nombre+"Vendedores: ";
    }
}
