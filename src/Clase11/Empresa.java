package Clase11;
import javax.swing.JOptionPane;
import java.time.Year;

public class Empresa {
    static String mn="";
    static double m=0;
    //static int aa=2026;
    static int aa=Year.now().getValue();
    
    public static void main(String arg[]){
        String d, c, n, dir;
        int ne, ae, an;
        double s, p;
        
        ne=Integer.parseInt(JOptionPane.showInputDialog("Digite cantidad de empleados"));
        Empleado[] e= new Empleado[ne];
        
        for(int i=0; i<ne; i++){
            d=JOptionPane.showInputDialog("Digite dni del empleado "+(i+1));
            c=JOptionPane.showInputDialog("Digite cargo del empleado "+(i+1));
            n=JOptionPane.showInputDialog("Digite nombre del empleado "+(i+1));
            dir=JOptionPane.showInputDialog("Digite dirección del empleado "+(i+1));
            ae=Integer.parseInt(JOptionPane.showInputDialog("Digite año de entrada del empleado "+(i+1)));
            an=Integer.parseInt(JOptionPane.showInputDialog("Digite año de nacimiento del empleado "+(i+1)));
            s=Double.parseDouble(JOptionPane.showInputDialog("Digite sueldo basico del empleado "+(i+1)));
            p=Double.parseDouble(JOptionPane.showInputDialog("Digite porcentaje de bonificaciones del empleado "+(i+1)));
            
            e[i]=new Empleado(d, n, dir, ae, an, s, p);
            mayorAntiguedad(e);
            /*JOptionPane.showMessageDialog(null, "Empleado: "+e[i].getNombre()+
                    "\nAntigüedad: "+e[i].calcularAntiguedad(aa)+
                    "\nEdad: "+e[i].calcularEdad(aa)+
                    "\nSueldo con bonificaciones: "+e[i].calcularSueldoConBonificaciones());
            */
        }
        
        
    }
    
    public static void mayorAntiguedad(Empleado e[]){
        for (Empleado empleado : e) {
            if (empleado.calcularAntiguedad(aa) > m) {
                m = empleado.calcularAntiguedad(aa);
                mn = empleado.getNombre();
            }
        }
        JOptionPane.showMessageDialog(null, "El empleado con mayor antigüedad es "+
                mn+" que lleva "+m+" años en la empresa");
    }
}
