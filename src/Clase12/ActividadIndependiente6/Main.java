package Clase12.ActividadIndependiente6;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args){
        int n;
        double x,y,r;
        /*
        x=Double.parseDouble(JOptionPane.showInputDialog("Digite posición en X"));
        y=Double.parseDouble(JOptionPane.showInputDialog("Digite posición en Y"));
        r=Double.parseDouble(JOptionPane.showInputDialog("Digite posición del radio"));
        
        Circulo c = new Circulo(x,y,r);
        
        JOptionPane.showMessageDialog(null, "Posición en X: "+c.getX()+"\nPosición en Y: "+c.getY()+""
                + "\nRadio: "+c.getRadio()+"\nArea: "+c.area()+"\nLongitud de circunferencia: "+c.longitudCircunferencia());*/
        n=Integer.parseInt(JOptionPane.showInputDialog("Digite cantidad de circulos"));
        Circulo[] c = new Circulo[n];
        for(int i=0; i<n; i++){
            x=Double.parseDouble(JOptionPane.showInputDialog("Circulo "+(i+1)+": Digite posición en X"));
            y=Double.parseDouble(JOptionPane.showInputDialog("Circulo "+(i+1)+": Digite posición en Y"));
            r=Double.parseDouble(JOptionPane.showInputDialog("Circulo "+(i+1)+": Digite el radio"));
            c[i]=new Circulo(x,y,r);
        }
        
        for(Circulo circulo: c){
            JOptionPane.showMessageDialog(null, "Posición en X: "+String.format("%.1f", circulo.getX())+"\nPosición en Y: "
                    +String.format("%.1f", circulo.getY())+ "\nRadio: "+String.format("%.1f", circulo.getRadio())+"\nArea: "
                    +String.format("%.1f", circulo.area())+"\nLongitud de circunferencia: "+String.format("%.1f", circulo.longitudCircunferencia()));
        }
    }
}
