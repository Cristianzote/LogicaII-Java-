package Parcial;

import javax.swing.*;
import java.util.ArrayList;

public class docente {

    private int documentoi;
    private String nom;
    private int fn;
    private int añosexp;
    private double sueldoM;

    public docente(int documentoi, String nom, int fn, int añosexp, double sueldoM) {
        this.documentoi = documentoi;
        this.nom = nom;
        this.fn = fn;
        this.añosexp = añosexp;
        this.sueldoM = sueldoM;
    }

    public int getDocumentoi() {
        return documentoi;
    }

    public void setDocumentoi(int documentoi) {
        this.documentoi = documentoi;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getFn() {
        return fn;
    }

    public void setFn(int fn) {
        this.fn = fn;
    }

    public int getAñosexp() {
        return añosexp;
    }

    public void setAñosexp(int añosexp) {
        this.añosexp = añosexp;
    }

    public double getSueldoM() {
        return sueldoM;
    }

    public void setSueldoM(double sueldoM) {
        this.sueldoM = sueldoM;
    }

    public String Imprimirdocente() {
        String cad = "\nNombre: " + nom + "\nCedula: " + documentoi + "\nFecha de nacimiento: " + fn + "\nAños de exp: " + añosexp + "\nSueldo Minimo: " + sueldoM;
        return cad;
    }

    protected String cAñosexp() {
        if (añosexp >= 10) {
            return "Los años de experiencia son mayor a 10, tiene trayectoria amplia";
        } else {
            return "Los años de experiencia son menor que 10, tiene poca trayectoria";
        }

    }

    public static void main(String[] args) {
        ArrayList<Docente> d = new ArrayList<Docente>();

        int opcion = 0;

        while (opcion != 6) {
            opcion = Integer.parseInt(JOptionPane.showInputDialog("Introduce la opción que desees: "
                    + "\n1. Almacenar informacion de docente"
                    + "\n2. Determinar la trayectoria de un docente"
                    + "\n3. Modificar la fecha de nacimiento de un docente"
                    + "\n4. Consultar la informacion de docventes registrados"
                    + "\n5. Porcentaje de docentes con trayectoria amplia"
                    + "\n6. Salir"));

            switch (opcion) {
                case 1:

                    String documentoi = JOptionPane.showInputDialog("Digite su numero de documento");
                    String nom = JOptionPane.showInputDialog("Digite su nombre");
                    int fn = Integer.parseInt(JOptionPane.showInputDialog("Digite su fecha de nacimiento"));
                    String añosexp = JOptionPane.showInputDialog("Digite sus años de experiencia");
                    double sueldoM = Double.parseDouble(JOptionPane.showInputDialog("Digite su sueldo minimo"));

                    //d.add(new Docente(documentoi, nom, fn, añosexp, sueldoM));

                    break;

                case 2:
                    


                    break;
                    
                case 3:

                    break;
                    
                case 4:

                    break;
                    
                case 5:

                    break;
                    
                case 6:
                    JOptionPane.showMessageDialog(null, "Ha salido del sistema ");
                    break;
                    
                default:
                    JOptionPane.showMessageDialog(null, "Digite una opción valida");
                    break;
            }
        }
    }

    private static class Docente {

        public Docente() {
        }
    }

}
