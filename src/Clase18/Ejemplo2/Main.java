package Clase18.Ejemplo2;
import java.util.Scanner;

public class Main {
    public static void main(String a[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ingrese las dos coordenadas del punto: ");
        double x=sc.nextDouble();
        double y=sc.nextDouble();
        Punto p1=new Punto(x,y);
        System.out.println("ingrese el radio: ");
        double radio=sc.nextDouble();
        Circunferencia c1=new Circunferencia(radio);
        
        c1.setCentro(p1);
        //System.out.println("Area de la circunferencia: "+c1.calcularArea());
        
        System.out.println("CIRCUNFERENCIA: \n"+c1.toString()+"\n\n");
        //System.out.println("PUNTO: \n"+p1.toString()+"\n\n");
    }
}
