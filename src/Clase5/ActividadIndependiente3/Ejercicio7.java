package Clase5.ActividadIndependiente3;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite la cantidad de datos: ");
        int n = sc.nextInt();
        int[] arreglo = new int[n];
        
        for (int i = 0; i<n;i++){
            System.out.println("Digite el valor del dato "+(i+1)+": ");
            arreglo[i] = sc.nextInt();
        }
        
        int[] arreglo2 = new int[n];
        int j = 0;
        
        for(int i = arreglo.length; i>0; i--){
            arreglo2[j]=arreglo[i-1];
            j++;
        }
                
        System.out.println(Arrays.toString(arreglo));
        System.out.println(Arrays.toString(arreglo2));
    }
}
