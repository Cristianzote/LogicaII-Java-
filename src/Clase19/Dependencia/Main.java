package Clase19.Dependencia;

public class Main {
    public static void main(String a[]){
        Impresora impresora = new Impresora();
        Documento documento = new Documento("Bien o q?");
        
        impresora.imprimir(documento);
    }
}
