package Clase6;
import javax.swing.*;

//Matriz que sume todos los elementos de una matriz de n filas y m columnas. Mostrar el resultado
public class Ejercicio1 {
    
    public static void main(String[] args){
        int n=Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de columnas del arreglo:"));
        int m=Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de filas del arreglo:"));
        int mat[][] = new int[n][m];
        
        JOptionPane.showMessageDialog(null, "La suma de los elementos de la matriz es: "+sumarMatriz(llenarMatriz(mat)));
    }
    
    public static int[][] llenarMatriz(int mat[][]){
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                mat[i][j]=Integer.parseInt(JOptionPane.showInputDialog("Digite el valor de la posición "+i+", "+j));
            }
        }
        return mat;
    }
    
    public static int sumarMatriz(int[][] mat){
        int sum=0;
        
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                sum+=mat[i][j];
            }
        }
        return sum;
    }
}
