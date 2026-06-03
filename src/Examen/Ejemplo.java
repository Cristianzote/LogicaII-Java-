package Examen;
import java.util.Arrays;
import java.util.Scanner;

//Codigo donde el usuario ingrese numeros y decir cuales son pares
public class Ejemplo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arrNumeros = new int[5];
        boolean[] arrPares = new boolean[5];
        
        System.out.println("Digite los numeros: ");
        for(int i = 0; i<5; i++){
            System.out.println("Digite el "+(i+1)+"er numero: ");
            arrNumeros[i] = sc.nextInt();
        }
        
        for(int i = 0; i<5; i++){
            if(arrNumeros[i]%2==0){
                arrPares[i]=true;
            }else{
                arrPares[i]=false;
            }
        }
        
        System.out.println("Numeros: "+Arrays.toString(arrNumeros));        
        System.out.println("Cuales son pares: "+Arrays.toString(arrPares));
    }
}
