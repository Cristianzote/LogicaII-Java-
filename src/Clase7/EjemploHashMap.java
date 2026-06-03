package Clase7;
import java.util.HashMap;

public class EjemploHashMap {
    
    public static void main(String[] args){
        //Crear HashMap
        HashMap<String, String> capitalCities = new HashMap<>();
    
        //Añadir elementos// Add keys and values (Country, City)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Envigado"); // Duplicate
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);
        
        //Obtener valor de la llave
        capitalCities.get("England");
        System.out.println(capitalCities.get("England"));
        
        //Booleano de si la llave existe en el HashMap
        capitalCities.containsKey("Austria");
        capitalCities.containsKey("Sabaneta");
        System.out.println(capitalCities.containsKey("Sabaneta"));
        
        //Booleano de si el valor existe en el HashMap
        capitalCities.containsKey("Envigado");
        capitalCities.containsKey("Sabaneta");
        System.out.println(capitalCities.containsKey("Sabaneta"));
        
        //Remover llave y valor del HashMap (Regresa booleano)
        capitalCities.remove("England");
        
        //Limpiar el HashMap
        capitalCities.clear();
        
        //Booleano de si está vacio
        capitalCities.isEmpty();
        
        //Conjunto de llaves del HashMap
        capitalCities.keySet();
        
        //Numero de elementos del HashMap
        capitalCities.size();
        
        //Obtener valor de una llave, si no existe devuelve el valor por defecto asignado
        capitalCities.getOrDefault("Envigado", "Defecto");
        
        //Copiar todo de un HashMap a otro
        capitalCities.putAll(capitalCities);
        
    }
}
