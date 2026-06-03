package Clase11;
import javax.swing.JOptionPane;
//Cristian David ramirez Vargas
//Tema B: Llenar el vector con la suma de cada columna de matriz.
public class Quiz2 {
    
    public static void main(String[] args){
        int filas = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de filas"));
        int cols = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de filas"));
        int contCols;
        String msgVector="", msgMatriz="";
        
        int[][] matriz = new int[filas][cols];
        int[] vector = new int[cols];
        
        //Llenar matriz
        for(int i=0; i<matriz.length; i++){
            for(int j=0; j<matriz[0].length; j++){
                matriz[i][j]=Integer.parseInt(JOptionPane.showInputDialog("Digite valor de la posición "+i+", "+j));
                msgMatriz+=matriz[i][j]+", ";
            }
            msgMatriz+="\n";
        }
        
        //Llenar vector
        for(int i=0; i<matriz[0].length; i++){
            contCols=0;
            for(int j=0; j<matriz.length; j++){
                contCols+=matriz[j][i];
            }
            vector[i]=contCols;
            msgVector+=vector[i]+", ";
        }
        
        JOptionPane.showMessageDialog(null, "Matriz:\n"+msgMatriz
                + "\n\nVector:\n"+msgVector);
    }
}
