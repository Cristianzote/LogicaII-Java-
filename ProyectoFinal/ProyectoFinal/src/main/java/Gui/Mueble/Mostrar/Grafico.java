package Gui.Mueble.Mostrar;
import Clases.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class Grafico extends javax.swing.JPanel {

    int[] contTipo = new int[2];
    int[] contMaterial = new int[4];
    int[] contColor = new int[7];
    ArrayList<Mueble> lista;

    public Grafico(ArrayList<Mueble> mueble) {
        lista=mueble;
        for(Mueble m: lista){
            //Tipo
            if(m.getClass()==Silla.class){
                contTipo[0]++;
            }else{
                contTipo[1]++;
            }
            //Material
            switch (m.getMaterial()) {
                case "Madera" -> contMaterial[0]++;
                case "Aglomerado" -> contMaterial[1]++;
                case "Metal" -> contMaterial[2]++;
                default -> contMaterial[3]++;
            }
            //Color
            switch (m.getColor()) {
                case "Blanco" -> contColor[0]++;
                case "Gris" -> contColor[1]++;
                case "Beige" -> contColor[2]++;
                case "Negro" -> contColor[3]++;
                case "Cedro" -> contColor[4]++;
                case "Roble" -> contColor[5]++;
                default -> contColor[6]++;
            }
        }
        initComponents();
        generarGrafico(0);
    }
    
    private void generarGrafico(int i){
        DefaultPieDataset dataset = new DefaultPieDataset();
        JFreeChart chart; ChartPanel chartPanel;
        jPanel2.removeAll();
        switch(i){
            case 0:
                //Dataset
                dataset.setValue("Sillas: "+contTipo[0]+" ("+porcentaje(contTipo[0], lista.size())+"%)", contTipo[0]);
                dataset.setValue("Mesas: "+contTipo[1]+" ("+porcentaje(contTipo[1], lista.size())+"%)", contTipo[1]);
                chart = ChartFactory.createPieChart(
                    "Grafico de tipos", 
                    dataset, true, true, true);
                //Panel del gráfico
                chartPanel = new ChartPanel(chart);
                jPanel2.add(chartPanel, BorderLayout.CENTER);
                jPanel2.revalidate();
                jPanel2.repaint();
                break;
            case 1:
                //Dataset
                dataset.setValue("Madera: "+contMaterial[0]+" ("+porcentaje(contMaterial[0], lista.size())+"%)", contMaterial[0]);
                dataset.setValue("Aglomerado: "+contMaterial[1]+" ("+porcentaje(contMaterial[1], lista.size())+"%)", contMaterial[1]);
                dataset.setValue("Metal: "+contMaterial[2]+" ("+porcentaje(contMaterial[2], lista.size())+"%)", contMaterial[2]);
                dataset.setValue("Otro: "+contMaterial[3]+" ("+porcentaje(contMaterial[3], lista.size())+"%)", contMaterial[3]);
                chart = ChartFactory.createPieChart(
                    "Grafico de materiales", 
                    dataset, true, true, true);
                //Panel del gráfico
                chartPanel = new ChartPanel(chart);
                jPanel2.add(chartPanel, BorderLayout.CENTER);
                jPanel2.revalidate();
                jPanel2.repaint();
                break;
            case 2:
                //Dataset
                dataset.setValue("Blanco: "+contColor[0]+" ("+porcentaje(contColor[0], lista.size())+"%)", contColor[0]);
                dataset.setValue("Gris: "+contColor[1]+" ("+porcentaje(contColor[1], lista.size())+"%)", contColor[1]);
                dataset.setValue("Beige: "+contColor[2]+" ("+porcentaje(contColor[2], lista.size())+"%)", contColor[2]);
                dataset.setValue("Negro: "+contColor[3]+" ("+porcentaje(contColor[3], lista.size())+"%)", contColor[3]);
                dataset.setValue("Cedro: "+contColor[4]+" ("+porcentaje(contColor[4], lista.size())+"%)", contColor[4]);
                dataset.setValue("Roble: "+contColor[5]+" ("+porcentaje(contColor[5], lista.size())+"%)", contColor[5]);
                dataset.setValue("Otro: "+contColor[6]+" ("+porcentaje(contColor[6], lista.size())+"%)", contColor[6]);
                chart = ChartFactory.createPieChart(
                    "Grafico de colores", 
                    dataset, true, true, true);
                //Panel del gráfico
                chartPanel = new ChartPanel(chart);
                jPanel2.add(chartPanel, BorderLayout.CENTER);
                jPanel2.revalidate();
                jPanel2.repaint();
                break;
        }
    }
    
    private double porcentaje(int a, int b){
        return (a*100)/b;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        comboBoxGrafico = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();

        comboBoxGrafico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tipo", "Material", "Color" }));
        comboBoxGrafico.addActionListener(this::comboBoxGraficoActionPerformed);

        jLabel1.setText("Filtro:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(409, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(40, 40, 40)
                .addComponent(comboBoxGrafico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(305, 305, 305))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboBoxGrafico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanel2.setLayout(new javax.swing.BoxLayout(jPanel2, javax.swing.BoxLayout.LINE_AXIS));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void comboBoxGraficoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxGraficoActionPerformed
        generarGrafico(comboBoxGrafico.getSelectedIndex());
    }//GEN-LAST:event_comboBoxGraficoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> comboBoxGrafico;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
