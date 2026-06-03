package Clase10;
import java.util.Scanner;

public class EjercicioMetodosRecursivos {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int b, e;
        System.out.println("Ingrese la base: ");
        b=sc.nextInt();
        System.out.println("Ingrese el exponente: ");
        e=sc.nextInt();
        //System.out.println("El resultado de la potenciación es "+Potencia(b, e));
        System.out.println("El resultado de la potenciación (recursiva) es "+PotenciaRec(b, e));
    }
    
    public static int Potencia(int base, int exponente){
        int pot=1;
        for(int i=1; i<=exponente; i++){
            pot*=base;
        }
        return pot;
    }
    
    public static int PotenciaRec(int base, int exponente){
        if(exponente!=0){
            return base*PotenciaRec(base, exponente-1);
        }else{
            return 1;
        }
    }
}
