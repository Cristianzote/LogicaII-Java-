package Clase4.ParteB;
import javax.swing.JOptionPane;

public class Ej4 {
    public static void main(String args[]){
        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese N: "));
        int max=0, min=0, ac=0;
        float media;
        
        for(int i=0; i<n; i++){
            int j=Integer.parseInt(JOptionPane.showInputDialog("Digite el "+(i+1)+"er número: "));
            ac+=j;
            //ac=ac+j;
            
            if (i==00){
                max=j;
                min = j;
            }
                
            if(j>max)
                max=j;
            else if (j<min)
                min=j;
            
            if(i==(n-1)){
                media=ac/(i+1);
                JOptionPane.showMessageDialog(null,"La media es: "+media+"\nEl minimo es: "+min+"\nEl maximo es: "+max);
            }
        }
    }
}
