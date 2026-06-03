package Clase3;
import javax.swing.*;

public class Ejemplo6 {
    public static void main(String[] args){
        int n, fact = 1, cont = 1;
        n=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero al que se le calculara el factorial: "));
        
        do{
            fact *= cont;
            cont++;
        }while(cont<=n);
        
        JOptionPane.showMessageDialog(null, "El factorial de "+n+" es: "+fact);
    }
}
