package Clase19.ActivividadIndependiente9;
import java.util.ArrayList;
public class Main {
    public static void main(String args[]){
        ArrayList<Componente> componentes = new ArrayList<Componente>();
        componentes.add(new Componente("AAA", "Comp1", 200));
        componentes.add(new Componente("BBB", "Comp2", 200));
        componentes.add(new Componente("CCC", "Comp3", 500));
        componentes.add(new Componente("DDD", "Comp4", 200));
        componentes.add(new Componente("EEE", "Comp5", 100));
        
        Aparato a = new Aparato("ASDF", 1000, 0);
        
        a.c= componentes;
        
        System.out.println(a.toString());
    }
}
