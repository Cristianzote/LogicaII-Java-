package Gui;


//Importación de modelos
import Clases.*;
//Importación de vistas
import Gui.Mueble.*;
import Gui.Mueble.Mostrar.*;
import Gui.Cliente.*;
import Gui.Compra.*;
import java.awt.CardLayout;
//Importación de librerias
import java.time.LocalDate;
import java.util.ArrayList;

public final class Main extends javax.swing.JFrame {
    ArrayList<Cliente> cliente = new ArrayList<>();
    ArrayList<Compra> compra = new ArrayList<>();
    ArrayList<Mueble> mueble = new ArrayList<>();
    ArrayList<DetalleCompra> detalleCompra = new ArrayList<>();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Main.class.getName());

    //DefaultPieDataset data = new DefaultPieDataset();
    /**
     * Creates new form Main
     */
    public Main() {
        initComponents();
        crearDatosDePrueba();
        //getContentPane().add(new Prueba(), "Prueba");
        getContentPane().add(new MostrarProductos(mueble), "MostrarProductos");
        getContentPane().add(new CrearSilla(cliente, compra, mueble, detalleCompra), "CrearSilla");
        getContentPane().add(new CrearMesa(cliente, compra, mueble, detalleCompra), "CrearMesa");
        getContentPane().add(new CrearCompra(cliente, compra, mueble, detalleCompra), "CrearCompra");
        getContentPane().add(new MostrarCompra(cliente, compra, mueble, detalleCompra), "MostrarCompra");
        getContentPane().add(new CrearCliente(cliente, compra, mueble, detalleCompra), "CrearCliente");
        getContentPane().add(new MostrarCliente(cliente, compra, mueble, detalleCompra), "MostrarCliente");
        getContentPane().add(new Grafico(mueble), "Porcentaje");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenuItem8 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem7 = new javax.swing.JMenuItem();
        jMenuItem6 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Muebleria");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1366, 768));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 577, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, "card2");

        jMenu1.setText("Producto");

        jMenuItem1.setText("Mostrar productos");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        jMenu1.add(jMenuItem1);

        jMenuItem2.setText("Crear Silla");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        jMenu1.add(jMenuItem2);

        jMenuItem3.setText("Crear Mesa");
        jMenuItem3.addActionListener(this::jMenuItem3ActionPerformed);
        jMenu1.add(jMenuItem3);

        jMenuItem8.setText("Grafico");
        jMenuItem8.addActionListener(this::jMenuItem8ActionPerformed);
        jMenu1.add(jMenuItem8);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Compra");

        jMenuItem4.setText("Mostrar compras");
        jMenuItem4.addActionListener(this::jMenuItem4ActionPerformed);
        jMenu2.add(jMenuItem4);

        jMenuItem5.setText("Registrar compra");
        jMenuItem5.addActionListener(this::jMenuItem5ActionPerformed);
        jMenu2.add(jMenuItem5);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Cliente");

        jMenuItem7.setText("Mostrar clientes");
        jMenuItem7.addActionListener(this::jMenuItem7ActionPerformed);
        jMenu3.add(jMenuItem7);

        jMenuItem6.setText("Registrar cliente");
        jMenuItem6.addActionListener(this::jMenuItem6ActionPerformed);
        jMenu3.add(jMenuItem6);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    //Eventos para mostrar los paneles en el layout:
    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        //Mostrar panel de mostrar productos
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "MostrarProductos");
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        //Mostrar panel de crear silla
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "CrearSilla");
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        //Mostrar panel de crear mesa
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "CrearMesa");
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        //Mostrar panel de mostrar compras
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "MostrarCompra");
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
        //Mostrar panel de registrar compras
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "CrearCompra");
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
        //Mostrar panel de registrar cliente
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "CrearCliente");
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    private void jMenuItem7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem7ActionPerformed
        //Mostrar panel de registrar cliente
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "MostrarCliente");
    }//GEN-LAST:event_jMenuItem7ActionPerformed

    private void jMenuItem8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem8ActionPerformed
        //Mostrar panel de registrar cliente
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), "Porcentaje");
    }//GEN-LAST:event_jMenuItem8ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Main().setVisible(true));
    }
    //LocalDate myObj = LocalDate.now();
    
    public void crearDatosDePrueba(){
        //Clientes
        cliente.add(new Cliente("1", "Cristian", LocalDate.of(2004, 5, 30)));
        cliente.add(new Cliente("2", "David", LocalDate.of(2005, 12, 1)));
        cliente.add(new Cliente("3", "Ramirez", LocalDate.of(2006, 8, 15)));
        cliente.add(new Cliente("4", "Vargas", LocalDate.of(2007, 1, 13)));
        
        //Muebles
        mueble.add(new Silla("1", "Madera", "Silla linda", 50000, "Blanco", 5, "Cuero", "Gris Claro", 5));
        mueble.add(new Silla("2", "Aglomerado", "Silla linda 2", 60000, "Gris", 8, "Cuero sintetico", "Otro", 10));
        mueble.add(new Silla("3", "Metal", "Silla linda 3", 70000, "Beige", 9, "Otro", "Roble", 15));
        
        mueble.add(new Mesa("4", "Madera", "Mesa linda", 100000, "Negro", 10, "Rectangular", 10, 5, "Madera"));
        mueble.add(new Mesa("5", "Otro", "Mesa linda 2", 200000, "Cedro", 12, "Cuadrada", 10, 10, "Vidrio"));
        mueble.add(new Mesa("6", "Madera", "Mesa linda 3", 300000, "Negro", 13, "Redonda", 2, 5, "Otro"));
        
        //Detalles
        detalleCompra.add(new DetalleCompra(mueble.get(2), 5));
        detalleCompra.add(new DetalleCompra(mueble.get(2), 1));
        detalleCompra.add(new DetalleCompra(mueble.get(0), 1));
        detalleCompra.add(new DetalleCompra(mueble.get(1), 5));
        //detalleCompra.add(new DetalleCompra(mueble.get(2), 3));
        
        //Compras
        compra.add(new Compra(cliente.get(0)));
        compra.get(0).agregarDetalle(detalleCompra.get(0));
        compra.get(0).procesarCompra();
        
        compra.add(new Compra(cliente.get(0)));
        compra.get(1).agregarDetalle(detalleCompra.get(1));
        compra.get(1).agregarDetalle(detalleCompra.get(2));
        compra.get(1).agregarDetalle(detalleCompra.get(3));
        compra.get(1).procesarCompra();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JMenuItem jMenuItem7;
    private javax.swing.JMenuItem jMenuItem8;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
