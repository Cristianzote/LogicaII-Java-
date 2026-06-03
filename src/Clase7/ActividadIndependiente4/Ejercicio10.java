package Clase7.ActividadIndependiente4;
import javax.swing.*;

public class Ejercicio10 {
    public static void main(String[] args){
        int m=Integer.parseInt(JOptionPane.showInputDialog("Digite numero de columnas: "));
        int[][] ar = new int[2][m];
        int cont=0;
        
        for(int i=0; i<2; i++){
            for(int j=0; j<m;j++){
                ar[i][j]=Integer.parseInt(JOptionPane.showInputDialog("Digite el valor de "+i+", "+j));
            }
        }
        
        for(int i=0; i<m; i++){
            cont+=ar[0][i]*ar[1][i];
        }
        
        JOptionPane.showMessageDialog(null, "El producto escalar de la matriz es: "+cont);
    }
}
