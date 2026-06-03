package Clase19.Interfaces;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gui1 extends JFrame{
    JButton botonCopiar;
    JTextField campoValor,resultado;
    
    public Gui1(){
        setLayout(new FlowLayout());
        add(new JLabel("Valor"));
        campoValor = new JTextField(5);
        add(campoValor);
        botonCopiar = new JButton("Copiar");
        add(botonCopiar);
        botonCopiar.addActionListener(new OyenteBoton());
        add(new JLabel("Copia"));
        resultado = new JTextField(6);
        add(resultado);
        setSize(400, 100);
        setVisible(true);
    }
    
    public static void main(String a[]){
        Gui1 ventana = new Gui1();
    }
    
    class OyenteBoton implements ActionListener{
        public void actionPerformed(ActionEvent e){
            String valor = campoValor.getText();
            resultado.setText(valor);
        }
    }
}
