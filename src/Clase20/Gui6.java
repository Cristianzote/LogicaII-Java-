package Clase20;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gui6 extends JFrame{
    JMenuBar barra;
    JMenu archivo, edicion;
    JMenuItem opcion1, opcion2, opcion3, submenu1, submenu2;
    
    public Gui6(){
        FlowLayout F = new FlowLayout();
        F.setAlignment(0);
        setLayout(F);
        
        barra = new JMenuBar();
        add(barra);
        
        archivo = new JMenu("Archivo");
        barra.add(archivo);
        edicion = new JMenu("Edición");
        barra.add(edicion);
        
        opcion1 = new JMenuItem("Opción 1");
        opcion2 = new JMenuItem("Opción 2");
        opcion3 = new JMenu("Opción 3");
        submenu1 = new JMenuItem("submenu 1");
        submenu2 = new JMenuItem("submenu 2");
        
        archivo.add(opcion1);
        archivo.add(opcion2);
        archivo.add(new JSeparator());
        archivo.add(opcion3);
        
        opcion3.add(submenu1);      
        opcion3.add(submenu2);
        submenu2.addActionListener(new menu1());
        
        setSize(1305, 700);
        setVisible(true);
        setTitle("Sistema IUE");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public static void main (String args[]){
        Gui6 ventana = new Gui6();
    }
    
    class menu1 implements ActionListener{
        public void actionPerformed(ActionEvent e){
            Gui4 ventana2 = new Gui4();
        }
    }
    
}
