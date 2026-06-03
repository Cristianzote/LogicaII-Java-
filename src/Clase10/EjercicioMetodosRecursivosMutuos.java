package Clase10;
import java.util.Scanner;

public class EjercicioMetodosRecursivosMutuos {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();
        System.out.print("El valor absoluto de "+n+" es: "+ValorAbsoluto(n));
        
        
    }
    
    public static int ValorAbsoluto(int n){
        if(n<0){
            return Negativo(n);
        }else{
            return n;
        }
    }
    
    public static int Negativo (int n){
        return ValorAbsoluto(-n);
    }
    
    
}
