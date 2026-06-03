package Clase10;
import java.util.Scanner;

public class EjemploMetodosRecursivosMutuos {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Digite numero");
        n=sc.nextInt();
        
        if(par(n)){
            System.out.println("El numero es par");
        }else{
            System.out.println("El numero es impar");
        }
    }
    
    public static boolean par(int n){
        if(n==0){
            return true;
        }else{
            return(impar(n-1));
        }
    }
    
    public static boolean impar(int n){
        if(n==0){
            return false;
        }else{
            return par(n-1);
        }
    }
}
