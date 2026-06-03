package Clase23;

import Clase22.Empleado;
import static Clase23.GuiAdmin.controlador;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class GuiTabla extends javax.swing.JFrame {

    static ArrayList<Empleado> em;
    //public datos[] = new 
    public GuiTabla(ArrayList<Empleado> empleado) {
        em = empleado;
        initComponents();
        for(Empleado e: controlador.getEmpleados()){
            cargarTabla();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 25, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[], ArrayList<Empleado> empleado) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GuiTabla(empleado).setVisible(true);
            }
        });
        
        
    }
    
    private void cargarTabla() {

        String[] columnas = {
            "Nombre", "Ciudad", "Genero", "Casado", "Experiencia"
        };

        Object[][] datos = new Object[controlador.getEmpleados().size()][columnas.length];

        for (int i = 0; i < controlador.getEmpleados().size(); i++) {
            Empleado e = controlador.getEmpleados().get(i);

            datos[i][0] = e.getNombre();
            datos[i][1] = e.getCiudad();
            datos[i][2] = e.getGenero();
            datos[i][3] = e.isCasado();
            datos[i][4] = e.getExperiencia();
        }

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTable1.setModel(modelo);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
