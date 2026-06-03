package Clase7;
import java.util.ArrayList;
import java.util.Scanner;

public class EjemploArrayList {
    static Scanner sc=new Scanner(System.in);
    
    public static void main(String[] args){
        ArrayList<ArrayList> matriz = new ArrayList<ArrayList>();
        ArrayList list = new ArrayList<>();
        
        System.out.println("Ingrese el numero de filas: ");
        int n=sc.nextInt();
        
        System.out.println("Ingrese el numero de columnas: ");
        int m=sc.nextInt();
        
        llenarMatriz(matriz, n, m);
        System.out.println("Matriz: ");
        System.out.println(matriz.toString());
        
        matrizEnLista(matriz, n, m, list);
        System.out.println("Vector: ");
        System.out.println(list.toString());
        
        
    }
    
    public static void llenarMatriz(ArrayList<ArrayList> v, int nf, int nc){
        for(int i=0; i<nf;i++){
            ArrayList<Integer> vectorFila = new ArrayList<>();
            for(int j=0;j<nc; j++){
                System.out.println("Ingrese un numero: ");
                v.add(vectorFila);
            }
        }
    }
    
    public static void matrizEnLista(ArrayList<ArrayList> m, int nf, int nc, ArrayList b){
        for(int i=0; i<nf; i++){
            for(int j=0; j<nc; j++){
                ArrayList a = m.get(i);
                Object o = a.get(j);
                b.add(o);
            }
        }
    }
}
