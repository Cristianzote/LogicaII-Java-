package Clase23;

import Clase22.ControladorEmpresa;
import Clase22.Empleado;
import Clase22.Empresa;
import static Clase23.GuiAdmin.controlador;
import static Clase23.GuiAdmin.controladorEmpresa;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class GuiMostrarEmpresas extends javax.swing.JFrame {
ArrayList<Empresa> em;
    public GuiMostrarEmpresas(ArrayList<Empresa> empresas) {
        em = empresas;
        initComponents();
        cargarTabla();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "NIT", "Nombre", "Empleados"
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
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
    //ControladorEmpresa controladorEmpresa = new ControladorEmpresa();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GuiMostrarEmpresas(controladorEmpresa.getEmpresas()).setVisible(true);
            }
        });
    }

    private void cargarTabla() {

        String[] columnas = {
            "Nit", "Nombre", "Empleados"
        };

        Object[][] datos = new Object[em.size()][columnas.length];

        for (int i = 0; i < em.size(); i++) {
            Empresa e = em.get(i);

            datos[i][0] = e.getNit();
            datos[i][1] = e.getNombre();
            datos[i][2] = e.getEmpleados().toString();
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
