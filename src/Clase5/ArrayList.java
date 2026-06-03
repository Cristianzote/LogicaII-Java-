package Clase5;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList {
    public static void main(String args[]){
        ArrayList<String> cars = new ArrayList<String>(); // Create an ArrayList object
        cars.add("Renault"); //Añadir valor
        cars.add("Mazda");
        cars.set(1, "Chevrolet"); // Editar el valor de la posición
        cars.get(1); //Obtener el valor de la posición
        cars.remove(1); //Eliminar posición
        //cars.clear();
        cars.size(); //Obtener longitud del arreglo
        cars.iterator(); //Obtener iterador
        cars.isEmpty(); //Booleano de si esta vacio
        //cars.indexOf(E); Posición de la primera aparición del parametro
        //cars.lastIndexOf(E); Posición de la ultima aparición del parametro
        //cars.contains(); Booleano de si contiene el parametro
        cars.toString();// String de los elementos de la lista
        cars.toArray();// Array de los elementos de la lista
        
        Iterator<String> it = cars.iterator();//Obtener iterador
        it.hasNext(); //Booleano de si tiene mas iteraciones
        it.next(); //String del siguiente elemento de la lista
        it.remove(); //Eliminar el elemento actual
        
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        
        System.out.println(cars.iterator());
    }
}
