package Clase19.Dependencia;

public class Impresora {
    public void imprimir(Documento documento){
        String texto = documento.getTexto();
        System.out.println(texto);
    }
}
