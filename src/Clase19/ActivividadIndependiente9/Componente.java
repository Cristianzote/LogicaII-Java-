package Clase19.ActivividadIndependiente9;

public class Componente {
    String codigo;
    String nombre;
    double precio;

    public Componente(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    @Override
    public String toString(){
        String msg="Codigo: "+codigo+"\nPrecio: "+precio+
                "\nNombre: "+nombre;
        return msg;
    }
}
