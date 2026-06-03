package Clase12;
import javax.swing.JOptionPane;
//La empresa informatica "Apps Technology" nesecita

//Metodos: Contructor con y sin parametros, getNombre, clasificación de edad (21principiante, 35intermedio, senior,
//

//Programador (especialización de empleado= clase que hereda de Empleado todos sus atributos y metodos. At: LineasDeCodigoPorHora,
//LenguajeDominante. Met: Contructor
public class Main {
    public static void main(String[] args){
        Programador p = new Programador(5, "Java", "Cristian", "321", 40, true, 20);
        Empleado e = new Empleado("Cros", "321", 21, false, 2000000);
        
        JOptionPane.showMessageDialog(null, e.ImprimirEmpleado());
        JOptionPane.showMessageDialog(null, p.ImprimirEmpleado());
    }
}
