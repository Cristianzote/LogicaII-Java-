package Clase12;

public class Empleado {
    private String nombre;
    private String cedula;
    private int edad;
    private boolean casado;
    private double salario;

    public Empleado() {
    }

    public Empleado(String nombre, String cedula, int edad, boolean casado, double salario) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.casado = casado;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String ImprimirEmpleado(){
        String cad="\nNombre: "+nombre+"\nCedula: "+cedula+"\nEdad: "+edad+"\nEstado civil: ";
        if(casado)
            cad+="casado";
        else
            cad+="soltero";
        cad+="\nSalario:"+salario;
        return cad;
    }
        
        protected String clasificacion(){
            if(edad<=21){
                return "Principiante";
            }else if (edad<=35){
                return "Intermedio";
            }else{
                return "Senior";
            }
        }
        
        public double AumentarSalario(double incremento){
            return salario = salario+(salario*(incremento/100));
        }
       
}