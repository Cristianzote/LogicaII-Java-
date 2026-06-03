package Clase5.ActividadIndependiente3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args){
        
        /*ArrayList<Integer> lista = new ArrayList<>();
        ArrayList<Integer> lista2 = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        lista.add(2);
        lista.add(1);
        
        for(int i=lista.size(); i>0;i--){
            lista2.add(lista.get(i-1));
        }
        System.out.println(lista);
        System.out.println(lista2);
        
        if(lista.toString() == null ? lista2.toString() == null : lista.toString().equals(lista2.toString())){
            System.out.println("El vector es capicua");
        }
        else{
            System.out.println("El no vector es capicua");
        }*/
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
        
        if(Arrays.toString(arreglo) == null ? Arrays.toString(arreglo2) == null : Arrays.toString(arreglo).equals(Arrays.toString(arreglo2))){
            System.out.println("El vector es capicua");
        }
        else{
            System.out.println("El no vector es capicua");
        }
    }
    
}
