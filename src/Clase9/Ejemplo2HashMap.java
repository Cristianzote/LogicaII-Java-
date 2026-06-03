package Clase9;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class Ejemplo2HashMap {
    public static void main(String[] args){
        HashMap<String, Integer> frutas = new HashMap<>();
        HashMap<String, Integer> frutasYVerduras = new HashMap<>();
        
        int cantidadManzanas, cantidadDuraznos;
        boolean hayNaranjas, hayExistencias;
        Set claves, todoDeLasFrutas;
        Collection valores;
        
        //Introducir información al hashmap
        frutas.put("Manzana", 3);
        frutas.put("Pera", 4);
        frutas.put("Banano", 5);
        frutas.put("Coco", 6);
        frutas.put("Naranja", 2);
        frutas.put("Pera", 8);
        //Introducir información de verduras
        frutasYVerduras.put("Lechuga", 7);
        
        //Mostrar
        System.out.println(frutas.toString());
        System.out.println("Hay "+frutas.size()+" tipos de frutas"+"\n");
        
        //Obtener y mostrar manzanas y duraznos
        cantidadManzanas=frutas.get("Manzana");
        System.out.println("Cantidad de manzanas: "+cantidadManzanas+"\n");
        cantidadDuraznos=frutas.getOrDefault("Durazno", 0);
        System.out.println("Cantidad de duraznos: "+cantidadDuraznos+"\n");
        
        //Remover fruta
        frutas.remove("Banano");
        System.out.println(frutas.toString());
        
        hayNaranjas=frutas.containsKey("Naranja");
        System.out.println("Venden naranjas?: "+hayNaranjas+"\n");
        
        hayExistencias=frutas.containsValue(0);
        System.out.println("Alguna fruta se agotó?: "+hayExistencias+"\n");
        
        claves=frutas.keySet();
        System.out.println("Las frutas que ofrecemos: "+claves+"\n");
        
        valores=frutas.values();
        System.out.println("Numero de unidades de cada fruta: "+valores+"\n");
        
        todoDeLasFrutas=frutas.entrySet();
        System.out.println("Información completa del conjunto de frutas: "+todoDeLasFrutas+"\n");
        
        frutasYVerduras.putAll(frutas);
        
        frutas.clear();
        
        //Verificar si hay elementos en el hashmap frutas
        System.out.println("Ya no hay elementos en frutas?: "+frutas.isEmpty()+"\n");
        
        //Mostrar todos los elementos
        System.out.println("Conjunto de frutas: "+frutas.toString()+"\n");
        System.out.println("Conjunto de frutas y verduras: "+frutasYVerduras.toString()+"\n");
    }
}
