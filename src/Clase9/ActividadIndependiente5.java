package Clase9;
import java.util.HashMap;
import javax.swing.*;

public class ActividadIndependiente5 {
    
    public static void main(String[] args){
        HashMap<String, Integer> municipios = new HashMap<String, Integer>();
        municipios.put("Envigado", 50);
        municipios.put("Itagüi", 20);
        municipios.put("Sabaneta", 50);
        municipios.put("Medellin", 10);
        boolean f=true;
        while(f){
            int opcion=Integer.parseInt(JOptionPane.showInputDialog(null, "Digite su opcion:\n"
                    + "1. Registrar municipio\n"
                    + "2. Mostar cantidad de municipios registrados\n"
                    + "3. Mostar municipios registrados\n"
                    + "4. Modificar altura de municipio\n"
                    + "5. Eliminar municipio\n"
                    + "6. Calcular promedio de altura\n"
                    + "7. Mostrar municipio(s) con la mayor altura\n"
                    + "8. Porcentaje de municipios con altura mayor a un numero\n"
                    + "9. Salir"));
            switch(opcion){
                case 1:
                    RegistrarMunicipio(municipios);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Municipios registrados: "+municipios.size());
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Municipios: "+municipios.toString());
                    break;
                case 4:
                    ModificarMunicipio(municipios);
                    break;
                case 5:
                    EliminarMunicipio(municipios);
                    break;
                case 6:
                    PromedioMunicipios(municipios);
                    break;
                case 7:
                    MunicipioAlturaMayor(municipios);
                    break;
                case 8:
                    MunicipioAlturaMayorANumero(municipios);
                    break;
                case 9:
                    JOptionPane.showMessageDialog(null, "Chao pescao");
                    f=false;
                    break;
            }
        
        }
    }
    
    public static void RegistrarMunicipio(HashMap<String, Integer> mun){
        String nombre=JOptionPane.showInputDialog(null, "Digite nombre del municipio");
        if(mun.containsKey(nombre)){
            JOptionPane.showMessageDialog(null, "Este municipio ya existe");
        }else{
            int altura=Integer.parseInt(JOptionPane.showInputDialog(null, "Digite altura de "+nombre));
            mun.put(nombre, altura);
            JOptionPane.showMessageDialog(null, "Municipio creado: "+nombre+" - "+altura);
        }
    }
    
    public static void ModificarMunicipio(HashMap<String, Integer> mun){
        String nombre=JOptionPane.showInputDialog(null, "Digite nombre del municipio a modificar");
        if(mun.containsKey(nombre)){
            int altura=Integer.parseInt(JOptionPane.showInputDialog(null, "Digite altura de "+nombre));
            mun.put(nombre, altura);
            JOptionPane.showMessageDialog(null, "Municipio modificado: "+nombre+" - "+altura);
        }else{
            JOptionPane.showMessageDialog(null, "Este municipio no existe");
        }
    }
    
    public static void EliminarMunicipio(HashMap<String, Integer> mun){
        String nombre=JOptionPane.showInputDialog(null, "Digite nombre del municipio a eliminar");
        if(mun.containsKey(nombre)){
            if(mun.remove(nombre)!=null){
                JOptionPane.showMessageDialog(null, "El municipio "+nombre+" ha sido eliminado");
            }else{
                JOptionPane.showMessageDialog(null, "Error eliminando a "+nombre);
            }
            
        }else{
            JOptionPane.showMessageDialog(null, "Este municipio no existe");
        }
    }
    
    public static void PromedioMunicipios(HashMap<String, Integer> mun){
        int total=0;
        for(int i: mun.values()){
            total+=i;
        }
        JOptionPane.showMessageDialog(null, "El promedio de la altura de los municipios es: "+(total/mun.size()));
    }
    
    public static void MunicipioAlturaMayor(HashMap<String, Integer> mun){
        String msg="";
        int mayor=0;
        
        for(String i: mun.keySet()){
            if(mayor<mun.get(i)){
                msg=("Municipios con la mayor altura: \n"+i+" - "+mun.get(i));
                mayor=mun.get(i);
            }else if(mayor==mun.get(i)){
                msg+=("\n"+i+" - "+mun.get(i));
            }
        }
        JOptionPane.showMessageDialog(null, msg);
    }
    
    public static void MunicipioAlturaMayorANumero(HashMap<String, Integer> mun){
        String msg="Municipios con la mayor altura: \n";
        int n=Integer.parseInt(JOptionPane.showInputDialog(null, "Digite altura a comparar"));
        float cont=0;
        float prom=0;
        
        for(String i: mun.keySet()){
            if(mun.get(i)>n){
                cont++;
            }
        }
        System.out.println("Cont: "+cont);
        System.out.println("Tamaño: "+cont);
        prom=(cont/mun.size()) * 100f;
        JOptionPane.showMessageDialog(null, "Municipios con la mayor altura: "+prom+"%");
    }
}
