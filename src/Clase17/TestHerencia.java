package Clase17;

public class TestHerencia {
    public static void main (String arg[]){
        Profesor profesor1=new Profesor("Cristian",21);
        ProfesorInterino interino1=new ProfesorInterino(10, "David", 25);
        
        Profesor profesor2=interino1;
        
        System.out.println("Profesor2 es un objeto de tipo profesor interino: " + (profesor2 instanceof ProfesorInterino));
        System.out.println("Profesor2 es un objeto de tipo profesor: " + (profesor2 instanceof Profesor));
        System.out.println("interino1 es un objeto de tipo profesor interino: " + (interino1 instanceof ProfesorInterino));
        System.out.println("interino1 es un objeto de tipo profesor: " + (interino1 instanceof Profesor));
        System.out.println("Profesor1 es un objeto de tipo profesor interino: " + (profesor1 instanceof ProfesorInterino));
        System.out.println("Profesor1 es un objeto de tipo profesor: " + (profesor1 instanceof Profesor));
    }
}
