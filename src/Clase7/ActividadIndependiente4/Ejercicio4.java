package Clase7.ActividadIndependiente4;
import java.util.Arrays;
import javax.swing.*;

public class Ejercicio4 {
    public static void main(String[] args){
        int n=Integer.parseInt(JOptionPane.showInputDialog("Digite dimensión de la matriz: "));
        int[][] ar = new int[n][n];
        String str = "";
        
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i==j){
                    ar[i][j]=1;
                }else{
                    ar[i][j]=0;
                }
            }
        }
        
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                str+=ar[i][j]+", ";
            }
            str+="\n";
        }
        
        JOptionPane.showMessageDialog(null, str);
    }
}
