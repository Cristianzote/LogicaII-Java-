package Examen;
import java.util.Scanner;
//Que el usuario digite un numero y decir cuantas veces es divisible entre 2 y decir cual es restante

public class ejemplo2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite un numero: ");
        int numero = sc.nextInt();
        int residuo = numero;
        boolean bandera=false;
        int cont=0;
        
        while(bandera==false){
            if(residuo%2==0){
                residuo=residuo/2;
                cont++;
            }else{
                bandera=true;
            }
        }
        
        System.out.println("El resuduo es: "+residuo);
        System.out.println("Cantidad de veces divisible entre 2: "+cont);
        
    }
}
