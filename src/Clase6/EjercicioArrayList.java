package Clase6;
import java.util.Scanner;
import java.util.ArrayList;

public class EjercicioArrayList {
    static Scanner sc = new Scanner(System.in);
    public static void main (String[] args){
        ArrayList lista = new ArrayList<>();
        int n;
        System.out.println("Ingrese cantidad de elementos: ");
        n=sc.nextInt();
        
        llenar_lista(lista, n);
        System.out.println("Lista");
        System.out.println(lista.toString());
        capicua(lista, n);
    }
    
    public static void llenar_lista(ArrayList a, int n){
        for(int i = 0; i<0; i++){
            System.out.println("Ingrese un elemento en la posición "+i);
            a.add(sc.nextInt());
        }
    }
    public static void capicua(ArrayList a, int n){
        boolean band = true;
        for(int i=0; i<(n/2);i++){
            if((a.get(i))!=(a.get(n-1-i)))
                band=false;
            
            if(band)
                System.out.println("Es capicúa");
            else
                System.out.println("No es capicúa");
        }
    }
}
