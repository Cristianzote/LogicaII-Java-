package Clase22;

import java.util.ArrayList;

public class Empresa {
    private String nit, nombre;
    private ArrayList<Empleado> empleados = new ArrayList<Empleado>();

    public Empresa(String nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
    }
    
    public void agregarEmpleado(Empleado empleado){
        empleados.add(empleado);
    }
    
    public String toString(){
        return "\n\nNit: "+nit+"\nNombre: "+nombre+"\nEmpleados:\n"+empleados.toString();
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }
    
    
}
