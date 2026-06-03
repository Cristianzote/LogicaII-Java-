package Clase10;
import Clase10.EjemploPOO;

public class EjemploPOO {
    public static void main(String[] args){
        Persona p1 = new Persona("Pepe", 37, "Medellin", 321);
        Persona p2 = new Persona("", 0, "", 0);
        
        System.out.println("P1: "
                + "\nNombre: "+p1.getNombre()
                + "\nEdad: "+p1.getEdad()
                + "\nCiudad: "+p1.getCiudad()
                + "\nTelefono: "+p1.getTelefono()
                + "\n"
                );
        System.out.println("P2: "
                + "\nNombre: "+p2.getNombre()
                + "\nEdad: "+p2.getEdad()
                + "\nCiudad: "+p2.getCiudad()
                + "\nTelefono: "+p2.getTelefono()
                + "\n"
                );
        
        p2.setNombre("Pepa"); p2.setEdad(50); p2.setCiudad("Itagüi"); p2.setTelefono(321);
        System.out.println("Edad P2: "+p2.getEdad());
        
    }
}
