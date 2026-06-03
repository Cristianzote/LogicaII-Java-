package Clase3;
import javax.swing.*;

//Algoritmo que cuente de 1 a 10
public class Ejemplo4 {
    public static void main(String args[]){
        int x=1;
        String str = "";
        String str2 = "";
        while(x<=10){
            //JOptionPane.showMessageDialog(null, x);
            //System.out.println(x);
            str += x + "\n";
            x=x+1;
        }
        
        for(int i=1; i<=10; i++){
            str2+= i + "\n";
        }
        JOptionPane.showMessageDialog(null, "While: " + str);
        JOptionPane.showMessageDialog(null, "For: " + str2);
    }
}
