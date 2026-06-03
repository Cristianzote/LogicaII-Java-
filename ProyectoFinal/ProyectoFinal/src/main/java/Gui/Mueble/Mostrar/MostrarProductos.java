package Gui.Mueble.Mostrar;
import Clases.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.NumberFormat;
import java.util.Locale;

public class MostrarProductos extends javax.swing.JPanel {
    NumberFormat formato = NumberFormat.getInstance(new Locale("es", "CO"));
    int contMesas;
    int contSillas;
    int contMadera;
    double acMadera;
    static ArrayList<Mueble> lista;
    public MostrarProductos(ArrayList<Mueble> mueble) {
        //Iniciar componentes
        lista=mueble;
        initComponents();
        cargarTabla();
        //Labels de información
        labelCantidadProductos.setText("Cantidad de productos: "+mueble.size());
        labelInfoMesas.setText("Mesas: "+contMesas+" ("+(contMesas*100/mueble.size())+"%)");
        labelInfoSillas.setText("Sillas: "+contSillas+" ("+(contSillas*100/mueble.size())+"%)");
        for(Mueble m: mueble){
            if(m.getMaterial().toString().equals("Madera")){
                contMadera++;
                acMadera+=m.getPrice();
            }
        }
        labelPromedioMadera.setText("Precio promedio de madera: $"+formato.format(acMadera/contMadera));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelOpciones = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        labelCantidadProductos = new javax.swing.JLabel();
        labelInfoMesas = new javax.swing.JLabel();
        labelInfoSillas = new javax.swing.JLabel();
        labelOrganizar = new javax.swing.JLabel();
        comboBoxOrganizar = new javax.swing.JComboBox<>();
        labelPromedioMadera = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1366, 768));

        jLabel1.setText("Mostrar Productos");

        labelCantidadProductos.setText("Cantidad de productos");

        labelInfoMesas.setText("Mesas:");

        labelInfoSillas.setText("Sillas: ");

        labelOrganizar.setText("Organizar por: ");

        comboBoxOrganizar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Stock ↓", "Stock ↑", "Precio ↓", "Precio ↑", "Codigo ↓", "Codigo ↑" }));
        comboBoxOrganizar.addActionListener(this::comboBoxOrganizarActionPerformed);

        labelPromedioMadera.setText("jLabel2");

        javax.swing.GroupLayout panelOpcionesLayout = new javax.swing.GroupLayout(panelOpciones);
        panelOpciones.setLayout(panelOpcionesLayout);
        panelOpcionesLayout.setHorizontalGroup(
            panelOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOpcionesLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(45, 45, 45)
                .addGroup(panelOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelInfoSillas)
                    .addGroup(panelOpcionesLayout.createSequentialGroup()
                        .addComponent(labelInfoMesas)
                        .addGap(170, 170, 170)
                        .addComponent(labelOrganizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(comboBoxOrganizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(91, 91, 91)
                        .addComponent(labelPromedioMadera))
                    .addComponent(labelCantidadProductos))
                .addContainerGap(678, Short.MAX_VALUE))
        );
        panelOpcionesLayout.setVerticalGroup(
            panelOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOpcionesLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(labelCantidadProductos)
                .addGroup(panelOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelOpcionesLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel1))
                    .addGroup(panelOpcionesLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelInfoMesas)
                            .addComponent(labelOrganizar)
                            .addComponent(comboBoxOrganizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelPromedioMadera))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelInfoSillas)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Tipo", "Código", "Material", "Descripción", "Precio", "Color", "Stock", "Material tapiz", "Color tapiz", "Densidad espuma", "Forma de tapa", "Ancho", "Largo", "Material de tapa"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelOpciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelOpciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 648, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void comboBoxOrganizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxOrganizarActionPerformed
        organizarLista(comboBoxOrganizar.getSelectedIndex(), lista);
        cargarTabla();
    }//GEN-LAST:event_comboBoxOrganizarActionPerformed


    void organizarLista(int opcion, ArrayList<Mueble> m){
        switch(opcion){
            case 0: //Cantidad de stock (descendente)
                m.sort((p1, p2) -> Double.compare(p2.getCantdisponible(), p1.getCantdisponible()));
                break;
            case 1: //Cantidad de stock (ascendente)
                m.sort((p1, p2) -> Double.compare(p1.getCantdisponible(), p2.getCantdisponible()));
                break;
            case 2: //Precio (descendente)
                m.sort((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
                break;
            case 3: //Precio (ascendente)
                m.sort((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));
                break;
            case 4: //codigo (descendente)
                m.sort((p1, p2) -> p2.getCode().compareTo(p1.getCode()));
                break;
            case 5: //codigo (ascendente)
                m.sort((p1, p2) -> p1.getCode().compareTo(p2.getCode()));
                break;
        }
    }
    
    private void cargarTabla() {

        String[] columnas = {
            "Tipo", "Código", "Material", "Descripción", "Precio", "Color", "Stock",
            "Material tapiz", "Color tapiz", "Densidad espuma",
            "Forma tapa", "Ancho", "Largo", "Material tapa"
        };

        Object[][] datos = new Object[lista.size()][columnas.length];

        contMesas = 0;
        contSillas = 0;

        for (int i = 0; i < lista.size(); i++) {
            Mueble m = lista.get(i);

            datos[i][0] = (m instanceof Silla) ? "Silla" : "Mesa";
            datos[i][1] = m.getCode();
            datos[i][2] = m.getMaterial();
            datos[i][3] = m.getDescript();
            datos[i][4] = formato.format(m.getPrice());
            datos[i][5] = m.getColor();
            datos[i][6] = m.getCantdisponible();

            if (m instanceof Silla s) {
                datos[i][7] = s.getMattapiz();
                datos[i][8] = s.getTapizcolor();
                datos[i][9] = s.getDensidadesp();
                datos[i][10] = "-";
                datos[i][11] = "-";
                datos[i][12] = "-";
                datos[i][13] = "-";
                contSillas++;
            } else if (m instanceof Mesa me) {
                datos[i][7] = "-";
                datos[i][8] = "-";
                datos[i][9] = "-";
                datos[i][10] = me.getTopform();
                datos[i][11] = me.getDimal();
                datos[i][12] = me.getDiman();
                datos[i][13] = me.getTopmaterial();
                contMesas++;
            }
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
    private javax.swing.JComboBox<String> comboBoxOrganizar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel labelCantidadProductos;
    private javax.swing.JLabel labelInfoMesas;
    private javax.swing.JLabel labelInfoSillas;
    private javax.swing.JLabel labelOrganizar;
    private javax.swing.JLabel labelPromedioMadera;
    private javax.swing.JPanel panelOpciones;
    // End of variables declaration//GEN-END:variables
}
