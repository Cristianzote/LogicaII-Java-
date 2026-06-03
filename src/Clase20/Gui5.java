package Clase20;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
//Dos campos de texto, dos etiquetas y un botones

public class Gui5 extends JFrame {
    JTextField codigo, nombre;
    JButton bGuardar, bMostrarLista;
    ArrayList<Planeta> p = new ArrayList<>();
    
    public Gui5(){
        setLayout(new GridLayout(5,2));
        
        add(new JLabel("Codigo: "));
        codigo=new JTextField(18);
        add(codigo);
        
        add(new JLabel("Nombre: "));
        nombre=new JTextField(18);
        add(nombre);
        
        bGuardar = new JButton("Guardar");
        add(bGuardar);
        bGuardar.addActionListener(new GuardarListener());
        
        bMostrarLista = new JButton("Mostrar planetas");
        add(bMostrarLista);
        bMostrarLista.addActionListener(new MostrarListener());
        
        setSize(300, 150);
        setVisible(true);
        setTitle("Registrar Planetas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public static void main(String args[]){
        Gui5 ventana = new Gui5();
    }
    
    class GuardarListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            p.add(new Planeta(codigo.getText(), nombre.getText()));
            codigo.setText(null);
            nombre.setText(null);
            JOptionPane.showMessageDialog(null, "El planeta "+codigo.getText()+" se ha guardado ☻");
        }
    }
    
    class MostrarListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            String msg = "Lista de planetas: ";
            for(Planeta planeta: p){
                msg += planeta.toString();
            }
            JOptionPane.showMessageDialog(null, msg);
        }
    }
}
