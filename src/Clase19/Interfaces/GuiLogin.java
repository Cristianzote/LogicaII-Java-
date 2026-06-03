package Clase19.Interfaces;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GuiLogin extends JFrame{
    JButton botonVerificar;
    JTextField campoUsuario;
    JPasswordField campoPassword;
    JLabel labelInfo;
    
    public GuiLogin(){
        
        setLayout(new FlowLayout());
        
        add(new JLabel("Usuario"));
        campoUsuario = new JTextField(5);
        add(campoUsuario);
        
        add(new JLabel("Contraseña"));
        campoPassword = new JPasswordField(5);
        add(campoPassword);
        
        botonVerificar = new JButton("Iniciar sesión");
        add(botonVerificar);
        botonVerificar.addActionListener(new ListenerLoginButton());
        
        add(new JLabel("Mensaje:"));
        labelInfo = new JLabel("");
        add(labelInfo);
        
        setSize(400, 150);
        setVisible(true);
    }
    
    public static void main(String a[]){
        new GuiLogin();
    }
    
    class ListenerLoginButton implements ActionListener{
        public void actionPerformed(ActionEvent e){
            String user="cris", password="123";
            if(user.equals(campoUsuario.getText()) && password.equals(campoPassword.getText())){
                labelInfo.setText("Bienvenido");
            }else{
                labelInfo.setText("Usuario o contraseña incorrectos");
            }
        }
    }
}
