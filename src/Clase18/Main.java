
package Clase18;

public class Main {
    public static void main(String a[]){
        Vendedor v1=new Vendedor(1, "Adriana", "Arias");
        Vendedor v2=new Vendedor(2, "Beatriz", "Bonilla");
        Sucursal s1=new Sucursal(1, "Envigado");
        
        v1.setSucursal(s1);
        s1.setVendedor(v2, 0);
        
        v2.setSucursal(s1);
        s1.setVendedor(v2, 1);
        
        System.out.println(v1.toString());
        System.out.println(v2.toString());
        
        System.out.println(s1.toString());
        
        for(int i=0; i<2;i++){
            System.out.println(s1.getVendedor(i).getNombre());
        }
    }
}
