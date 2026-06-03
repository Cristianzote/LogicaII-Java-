package Clase20;

public class Planeta {
    private String codigo;
    private String nombre;

    public Planeta(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    
    public String toString(){
        return "\n\nCódigo: "+codigo+"\nNombre: "+nombre;
    }
}
