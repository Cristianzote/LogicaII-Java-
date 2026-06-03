package Clase17.ActividadIndependiente7.Ejercicio3;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        ArrayList<Electrodomestico> e = new ArrayList<>();
        boolean bandera = true;
        while(bandera){
            System.out.println("1. Ingresar electrodomestico:");
            System.out.println("2. Mostrar electrodomestico: ");
            System.out.println("3. Mostrar promedio de precios finales: ");
            System.out.println("4. Salir: ");
            
            switch(sc.nextInt()){
                case 1:
                    System.out.println("Digite codigo: ");
                    String cod=sc.next();
                    System.out.println("Digite precio base: ");
                    int pb=sc.nextInt();
                    System.out.println("Digite color: ");
                    String col=sc.next();

                    e.add(new Electrodomestico(cod, pb, col));
                    break;
                case 2:
                    System.out.println("Electrodomesticos: ("+e.size());
                    for(Electrodomestico elec: e){
                        System.out.println(elec.toString()+
                                "\nPrecio final: $"+elec.precioFinal()+"\n");
                    }
                    break;
                case 3:
                    double sumPrecioFinal=0;
                    for(Electrodomestico elec: e){
                        sumPrecioFinal+=elec.getPrecioBase();
                    }
                    System.out.println("Promedio: "+(sumPrecioFinal/e.size()));
                    break;
                case 4:
                    bandera=false;
                    break;
                default:
                    System.out.println("Digite nuevamente");
            }
        }
        
        
    }
}
