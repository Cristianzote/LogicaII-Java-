
package Clase4.ParteB;
import javax.swing.*;

public class Ej1 {
    public static void main(String args[]){
        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese N: "));
        int ac = 0;
        for(int i=0; i < n; i++){
            ac+=2*(i+1);
        }      
        JOptionPane.showMessageDialog(null, "La suma de la sucesión es : "+ac);
    }
}
