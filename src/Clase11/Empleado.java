package Clase11;

public class Empleado {
    private String dni, nombre, direccion;
    private int yearEntrada, yearNacimiento;
    private double sueldo, porcentajeBonificaciones;
    
    public void empleado(){
        dni = "";
        nombre = "";
        direccion = "";
        yearEntrada = 0;
        yearNacimiento = 0;
        sueldo = 0;
        porcentajeBonificaciones = 0;}

    public Empleado(String dni, String nombre, String direccion, int yearEntrada, int yearNacimiento, double sueldo, double porcentajeBonificaciones) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.yearEntrada = yearEntrada;
        this.yearNacimiento = yearNacimiento;
        this.sueldo = sueldo;
        this.porcentajeBonificaciones = porcentajeBonificaciones;
    }

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getYearEntrada() {
        return yearEntrada;
    }
    public void setYearEntrada(int yearEntrada) {
        this.yearEntrada = yearEntrada;
    }

    public int getYearNacimiento() {
        return yearNacimiento;
    }
    public void setYearNacimiento(int yearNacimiento) {
        this.yearNacimiento = yearNacimiento;
    }

    public double getSueldo() {
        return sueldo;
    }
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public double getPorcentajeBonificaciones() {
        return porcentajeBonificaciones;
    }
    public void setPorcentajeBonificaciones(double porcentajeBonificaciones) {
        this.porcentajeBonificaciones = porcentajeBonificaciones;
    }
    
    
    public int calcularAntiguedad(int a){
        return a-yearEntrada;
    }
    
    public int calcularEdad(int a){
        return a-yearNacimiento;
    }
    
    public double calcularSueldoConBonificaciones(){
        return sueldo+(sueldo*(porcentajeBonificaciones/100));
    }
}
