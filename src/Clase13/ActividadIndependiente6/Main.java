package Clase13.ActividadIndependiente6;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        /*

        String dni = JOptionPane.showInputDialog("Digite DNI");
        String nombre = JOptionPane.showInputDialog("Digite su nombre");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Digite edad"));
        String sexo = JOptionPane.showInputDialog("Digite su sexo");
        double peso = Double.parseDouble(JOptionPane.showInputDialog("Digite peso"));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite altura"));
        
        Persona p = new Persona(nombre, edad, dni, sexo, peso, altura);
        JOptionPane.showMessageDialog(null, "DNI: "+p.getDni()+"\nNombre: "+p.getNombre()+ "\nEdad: "+p.getEdad()+
        "\nSexo: "+p.getSexo()+"\nPeso: "+p.getPeso()+"\nAltura: "+p.getAltura()+"\nIMC: "+p.calcularIMC()+"\nEs mayor de edad: "+p.esMayorDeEdad());
        */
        
        ArrayList<Persona> p = new ArrayList<Persona>();
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de personas"));
        int contPesoIdeal=0;
        double porcentajePesoIdeal;
        
        for(int i=0; i<n;i++){

            String dni = JOptionPane.showInputDialog("Digite DNI");
            String nombre = JOptionPane.showInputDialog("Digite su nombre");
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Digite edad"));
            String sexo = JOptionPane.showInputDialog("Digite su sexo");
            double peso = Double.parseDouble(JOptionPane.showInputDialog("Digite peso"));
            double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite altura"));
            
            p.add(new Persona(nombre, edad, dni, sexo, peso, altura));
        }
        
        for (Persona persona: p){
            if(persona.calcularIMC()==0){
                //contPesoIdeal = contPesoIdeal+1;
                contPesoIdeal++;
            }
        }
        porcentajePesoIdeal=contPesoIdeal*100/p.size();
        JOptionPane.showMessageDialog(null, "Porcentaje de personas con peso ideal: %"+porcentajePesoIdeal);
    }
}
