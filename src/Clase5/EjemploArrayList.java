package Clase5;
import java.util.ArrayList;
import java.util.Iterator;

public class EjemploArrayList {
    public static void main(String[] args){
        ArrayList<Integer> lista = new ArrayList<>();

        lista.add(1);
        lista.add(2);
        lista.add(3);
        System.out.println("Lista con los elementos agregados: "+lista.toString());
        //System.out.println("Lista con los elementos agregados: ");
        //System.out.println(lista.toString());

        lista.remove(2);
        System.out.println("Lista sin el elemento eliminado: "+lista.toString());

        lista.add(1,2);
        System.out.println("Lista con el elemento modificado: "+lista.toString());

        System.out.println("¿La lista contiene el elemento 3?: "+lista.contains(3));

        System.out.println("Tamaño de la lista: "+lista.size());

        System.out.println("Elemento en la posición 0: "+lista.get(0));

        System.out.println("\nIterador:");
        Iterator<Integer> it = lista.iterator();
        int num;
        while(it.hasNext()){
            num=it.next();
            System.out.println(num);
            
        }
        
        System.out.println("Primera posición donde aparece el valor '2': "+lista.indexOf(2));
        
        lista.clear();
        System.out.println("Lista vacia: "+lista.toString());
        
        System.out.println("¿Lista vacia?: "+lista.isEmpty());
    }
}