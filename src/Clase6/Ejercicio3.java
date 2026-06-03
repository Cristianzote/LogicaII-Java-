package Clase6;
import javax.swing.JOptionPane;

public class Ejercicio3 {
    public static void main(String[] args){
        int n=Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de columnas de la matriz:"));
        int mat[][] = new int[n][n];
        
        JOptionPane.showMessageDialog(null, "La multiplicación de la diagonal de la matriz es: "+multiplicarDiagonal(llenarMatriz(mat)));
    }
    
    public static int[][] llenarMatriz(int mat[][]){
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                mat[i][j]=Integer.parseInt(JOptionPane.showInputDialog("Digite el valor de la posición "+i+", "+j));
            }
        }
        return mat;
    }
    
    public static int multiplicarDiagonal(int[][] mat){
        int m=1;
        
        for(int i=0;i<mat.length;i++){
            m*=mat[i][i];
        }
        return m;
    }
}
