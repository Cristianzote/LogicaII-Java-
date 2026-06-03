package Clase7.ActividadIndependiente4;
import javax.swing.*;

public class Ejercicio8 {
    public static void main(String[] args){
        //int==Integer
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de filas: "));
        int m = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de filas: "));
        int mayor=0;
        boolean mayorDefinido=false;
        int[][] arreglo = new int[n][m];
        String str="";
        
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arreglo[i][j]=Integer.parseInt(JOptionPane.showInputDialog(null, "Digite valor de la posición "+i+", "+j));
            }
        }
        
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(!mayorDefinido||j>mayor){
                    mayor = arreglo[i][j];
                    str="Columna: "+i+" Fila: "+j;
                }
                if(arreglo[i][j]==mayor){
                    str+="\nColumna: "+i+" Fila: "+j;
                }
            }
        }
        
        JOptionPane.showMessageDialog(null, str);
        
    }
}
