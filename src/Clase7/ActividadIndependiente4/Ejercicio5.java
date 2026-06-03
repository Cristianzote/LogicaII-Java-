package Clase7.ActividadIndependiente4;
import javax.swing.*;

public class Ejercicio5 {
    
    public static void main(String[] args){
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite n: "));
        int m = Integer.parseInt(JOptionPane.showInputDialog("Digite n: "));
        int o=0;
        String str="";
        //int o = Integer.parseInt(JOptionPane.showInputDialog("Digite o: "));
        int[][] ar = new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                str+=ar[i][j];
            }
            str+="\n";
        }
        JOptionPane.showMessageDialog(null, str);
        str="";
        int[] vec = new int[n*m];
        
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                vec[o]=ar[i][j];
                str+=ar[i][j]+", ";
                o++;
            }
        }
        JOptionPane.showMessageDialog(null, str);
    }
}
