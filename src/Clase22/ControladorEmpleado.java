package Clase22;

import java.util.ArrayList;

public class ControladorEmpleado {
    private ArrayList<Empleado> empleados = new ArrayList<Empleado>();

    public ControladorEmpleado(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }

    public ControladorEmpleado() {
    }
    
    public void guardarEmpleado(Empleado e){
        empleados.add(e);
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }
    
    public String listarEmpleados(){
        String lista="Los empleados registrados son: ";
        for(Empleado empleado: empleados){
            lista+="\n"+empleado.toString();
        }
        return lista;
    }
}
