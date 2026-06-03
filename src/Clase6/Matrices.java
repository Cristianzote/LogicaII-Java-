package Clase6;
import java.util.Scanner;

public class Matrices {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args){
        double mat[][] = new double[2][3];
        int numFilas=2, numCols=3;
        
        //Llenar arreglo
        for(int i=0;i<numFilas; i++){
            for(int j=0; j<numCols; i++){
                System.out.println("Ingrese un número: ");
                mat[i][j]=sc.nextDouble();
            }
        }
        //Imprimir arreglo
        for(int i=0; i<numFilas; i++){
            for(int j=0; i<numCols; i++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.print("\n");
        }
    }
}
