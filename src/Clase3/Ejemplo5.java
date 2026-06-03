package Clase3;
import java.util.Scanner;

public class Ejemplo5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        float num, sum = 0;
        
        System.out.print("Digite la cantidad de datos a sumar: ");
        n=sc.nextInt();
        
        for(int i=0; i < n; i++){
            System.out.print("Digite un número: ");
            num = sc.nextFloat();
            sum+=num;
        }
        
        System.out.print("La suma de los numeros ingresados es "+sum);
    }
}
