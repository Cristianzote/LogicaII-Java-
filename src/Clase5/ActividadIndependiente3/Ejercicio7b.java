package Clase5.ActividadIndependiente3;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio7b {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite la cantidad de datos: ");
        int n = sc.nextInt();
        int[] arreglo = new int[n];
        
        for (int i = 0; i<n;i++){
            System.out.println("Digite el valor del dato "+(i+1)+": ");
            arreglo[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arreglo));
        
        int a, j = arreglo.length-1;
        
        for(int i = 0; i<(arreglo.length/2); i++){
            //System.out.println("i: "+i);
            //System.out.println("j: "+j);
            a=arreglo[i];
            arreglo[i]=arreglo[j];
            arreglo[j]=a;
            j--;
            
        }
                
        System.out.println(Arrays.toString(arreglo));
    }
}
