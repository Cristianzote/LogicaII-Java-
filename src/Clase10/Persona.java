package Clase10;

public class Persona {
    
    //Atributos
    private String nombre;
    private int edad;
    private String ciudad;
    private int telefono;
    
    //Setters
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setEdad(int edad){
        this.edad=edad;
    }
    public void setCiudad(String ciudad){
        this.ciudad=ciudad;
    }
    public void setTelefono(int telefono){
        this.telefono=telefono;
    }
    
    //Getters
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public String getCiudad(){
        return ciudad;
    }
    public int getTelefono(){
        return telefono;
    }
    public
            
    //Constructor
    Persona(String nombre, int edad, String ciudad, int telefono){
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.telefono = telefono;
    }
    
    public static void main(String[] args){
        Persona Cristian = new Persona("Cristian", 21, "Envigüeto", 321);
        //Cristian.setNombre("David");
        System.out.println(Cristian.nombre);
    }
}
