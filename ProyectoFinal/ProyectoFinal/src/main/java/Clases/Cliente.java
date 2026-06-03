package Clases;
import java.time.LocalDate;

public class Cliente {
    private String ID;
    private String nombre;
    private LocalDate nacimiento;
   
    public Cliente(String iD, String nombre, LocalDate nacimiento) {
        this.ID = iD;
        this.nombre = nombre;
        this.nacimiento = nacimiento;
   }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getNacimiento() {
        return nacimiento;
    }

    public void setNacimiento(LocalDate nacimiento) {
        this.nacimiento = nacimiento;
    }
    
    
}
