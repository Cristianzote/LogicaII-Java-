package Clase20;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gui4 extends JFrame{
    JTextField nombre;
    JComboBox ciudades;
    String[] ciudadesList = {
  "Medellín", "Abejorral", "Abriaquí", "Alejandría", "Amagá", "Amalfi", "Andes",
  "Angelópolis", "Angostura", "Anorí", "Anzá", "Apartadó", "Arboletes", "Argelia",
  "Armenia", "Barbosa", "Bello", "Belmira", "Betania", "Betulia", "Briceño",
  "Buriticá", "Cáceres", "Caicedo", "Caldas", "Campamento", "Cañasgordas",
  "Caracolí", "Caramanta", "Carepa", "Carolina del Príncipe", "Caucasia",
  "Chigorodó", "Cisneros", "Ciudad Bolívar", "Cocorná", "Concepción",
  "Concordia", "Copacabana", "Dabeiba", "Donmatías", "Ebéjico", "El Bagre",
  "El Carmen de Viboral", "El Peñol", "El Retiro", "El Santuario", "Entrerríos",
  "Envigado", "Fredonia", "Frontino", "Giraldo", "Girardota", "Gómez Plata",
  "Granada", "Guadalupe", "Guarne", "Guatapé", "Heliconia", "Hispania",
  "Itagüí", "Ituango", "Jardín", "Jericó", "La Ceja", "La Estrella",
  "La Pintada", "La Unión", "Liborina", "Maceo", "Marinilla", "Montebello",
  "Murindó", "Mutatá", "Nariño", "Nechí", "Necoclí", "Olaya", "Pajonal",
  "Peque", "Pueblorrico", "Puerto Berrío", "Puerto Nare", "Puerto Triunfo",
  "Remedios", "Rionegro", "Sabanalarga", "Sabaneta", "Salgar", "San Andrés de Cuerquia",
  "San Carlos", "San Francisco", "San Jerónimo", "San José de la Montaña",
  "San Juan de Urabá", "San Luis", "San Pedro de los Milagros",
  "San Pedro de Urabá", "San Rafael", "San Roque", "San Vicente",
  "Santa Bárbara", "Santa Fe de Antioquia", "Santa Rosa de Osos",
  "Santo Domingo", "Santuario", "Segovia", "Sonson", "Sopetrán",
  "Támesis", "Tarazá", "Tarso", "Titiribí", "Toledo", "Turbo",
  "Uramita", "Urrao", "Valdivia", "Valparaíso", "Vegachí", "Venecia",
  "Vigía del Fuerte", "Yalí", "Yarumal", "Yolombó", "Yondó", "Zaragoza"};
    
    public Gui4(){
        setLayout(new FlowLayout());
        
        add(new JLabel("Nombre"));
        nombre = new JTextField(5);
        add(nombre);
        add(new JLabel("Ciudad"));
        ciudades = new JComboBox();
        
        for(String c: ciudadesList){
            ciudades.addItem(c);
        }
        add(ciudades);
        ciudades.addActionListener(new ButtonListener());
        setTitle("Selección de ciudad");
        setSize(500, 100);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public static void main(String args[]){
        Gui4 ventana = new Gui4();
    }
    
    class ButtonListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            nombre.getText();
            String ciudad = ciudades.getSelectedItem().toString();
            JOptionPane.showMessageDialog(null, nombre.getText()+" vive en "+ciudad);
        }
    }
}
