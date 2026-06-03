package Clase8;
import javax.swing.*;
import java.util.HashMap;
import java.util.Iterator;

public class Ejercicio1 {
    public static void main(String[] args){
        
        HashMap<String, Float> productos = new HashMap<String, Float>();
        productos.put("AAA", 2000f);
        productos.put("AAB", 22000f);
        productos.put("AAC", 23000f);
        productos.put("AAD", 1000f);
        productos.put("AAE", 500f);
        
        //JOptionPane.showMessageDialog(null, productos.values());
        int opcion=0;
        float precio;
        String codigo;
        
        while(opcion!=5){
            opcion=Integer.parseInt(JOptionPane.showInputDialog("Introduce la opción que desees: "
                    + "\n1. Introducir producto"
                    + "\n2. Modificar precio"
                    + "\n3. Mostrar todos los produtos"
                    + "\n4. Eliminar producto"
                    + "\n5. Salir"));
            
            switch(opcion){
                case 1:
                    codigo=JOptionPane.showInputDialog(null, "Digite clave del producto");
                    precio=Float.parseFloat(JOptionPane.showInputDialog(null, "Digite valor del producto"));
                    GuardarProducto(codigo, precio, productos);
                    break;
                case 2:
                    codigo=JOptionPane.showInputDialog(null, "Digite clave del producto");
                    ModificarProducto(codigo, productos);
                    break;
                case 3:
                    MostrarProductos(productos);
                    break;
                case 4:
                    codigo=JOptionPane.showInputDialog(null, "Digite clave del producto");
                    EliminarProducto(codigo, productos);
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "Ha salido del sistema ☻");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Digite una opción valida");
                    break;
            }
        }
    }
    
    public static void GuardarProducto(String c, float p, HashMap<String, Float> prod){
        if(prod.containsKey(c)){
            JOptionPane.showMessageDialog(null, "No se pudo introducir el producto.\nEl codigo ya existe.");
        }
        else{
            prod.put(c, p);
        }
    }
    
    public static void ModificarProducto(String c, HashMap<String, Float> prod){
        if(prod.containsKey(c)){
            float p=Float.parseFloat(JOptionPane.showInputDialog(null, "Digite valor del producto"));
            prod.put(c, p);
        }
        else
            JOptionPane.showMessageDialog(null, "Producto no encontrado");  
    }
    
    public static void MostrarProductos(HashMap<String, Float> prod){
        String msg="";
        
        //Metodo por iterador:
        /*String clave;
        Iterator<String> listaClavesProductos=prod.keySet().iterator();
        while(listaClavesProductos.hasNext()){
            clave=listaClavesProductos.next();
            str+=(clave+" - "+prod.get(clave)+"\n");
            System.out.println(prod.get(clave));
        }*/
        
        //Metodo ciclo for:
        for(String i: prod.keySet()){
            msg+=(i+" - "+prod.get(i)+"\n");
        }
        JOptionPane.showMessageDialog(null, "Lista de productos: \n\n"+str);
    }
    
    public static void EliminarProducto(String c, HashMap<String, Float> prod){
        //JOptionPane.showMessageDialog(null, "Producto eliminado: "+prod.remove(c));
        if(prod.containsKey(c)){
            JOptionPane.showMessageDialog(null, "Producto eliminado: \n"
                    +c+" - "+prod.remove(c));
        }
        else{
            JOptionPane.showMessageDialog(null, "No existe un producto con el codigo:\n"+c);
        }
    }
}
