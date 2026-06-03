package Clase18.Ejemplo4;

public class Main {
    public static void main(String ar[]){
        Libro l1=new Libro("Twisted ones", 5448454, "Scott", 2018);
        Pagina p1=new Pagina("Mi bomboooO!",0);
        Pagina p2=new Pagina("OOOOOOOOOOO!",1);
        Pagina p3=new Pagina("CLAD!",2);
        
        l1.añadirPagina(p1);
        l1.añadirPagina(p2);
        l1.añadirPagina(p3);
        
        for(int i=0;i<l1.getNumeroPaginas();i++){
            System.out.println(l1.getPagina(i).getContenido());
        }
    }
}
