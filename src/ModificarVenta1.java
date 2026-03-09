
import java.sql.Statement;
import java.sql.SQLException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/*
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class ModificarVenta1 extends javax.swing.JDialog {
    Config base = new Config();
    ConexionBD conexion = new ConexionBD();
    DefaultTableModel modeloVenta;
    Statement st;
    Connection conn;
    ResultSet rs;
    Ventana ventana = new Ventana();
   
    public ModificarVenta1(java.awt.Frame parent, boolean modal) {
        
         super(parent, modal);
    initComponents();
    modeloVenta = (DefaultTableModel) TablaVenta.getModel();

    // Inicializa conn con una conexión de base de datos
    try{
    conn = conexion.getConnection();}catch(Exception e){
         // Manejo de excepciones genéricas
    e.printStackTrace();
    JOptionPane.showMessageDialog(this, "Error al realizar la operación: " + e.getMessage());

    }
    // Ahora puedes llamar a MostrarVenta sin causar NullPointerException
    MostrarVenta();
    }
    public void MostrarVenta() {
        String sql = "Select *from Ventas;";
        System.out.println(sql);
        String[] datos = new String[6];
        try {
            st = conn.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                modeloVenta.addRow(datos);
            }
            TablaVenta.setModel(modeloVenta);
        } catch (SQLException error) {
            System.out.println("");
        }
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRound2 = new PanelRound();
        jLabel17 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        btnEliminarNoVenta = new javax.swing.JButton();
        txtIdVentaU1 = new javax.swing.JTextField();
        btnCambiarNoAsesor = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaVenta = new javax.swing.JTable();
        jLabel18 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        btnCambiarCampana = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        btnAplicarDescuentoG = new javax.swing.JButton();
        btnModificarFechaVenta = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel17.setText("No.Venta");

        btnEliminarNoVenta.setText("Eliminar");
        btnEliminarNoVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarNoVentaActionPerformed(evt);
            }
        });

        txtIdVentaU1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtIdVentaU1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdVentaU1ActionPerformed(evt);
            }
        });
        txtIdVentaU1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdVentaU1KeyReleased(evt);
            }
        });

        btnCambiarNoAsesor.setText("Aceptar");
        btnCambiarNoAsesor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarNoAsesorActionPerformed(evt);
            }
        });

        TablaVenta.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No. Venta", "No. Asesor", "No. Campaña", "Fecha De La Venta", "Descuento", "Total"
            }
        ));
        jScrollPane1.setViewportView(TablaVenta);

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel18.setText("Asesor");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel19.setText("Campaña");

        btnCambiarCampana.setText("Aceptar");
        btnCambiarCampana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarCampanaActionPerformed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel16.setText("Fecha de la venta");

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024", "2025", "2026", "2027", "2028", "2030" }));

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));

        jComboBox3.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel20.setText("Editar Fecha de la venta");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel21.setText("No.Venta");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel22.setText("Aplicar Descuento En venta");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel23.setText("No.Venta");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel24.setText("Descuento");

        btnAplicarDescuentoG.setText("Aceptar");
        btnAplicarDescuentoG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAplicarDescuentoGActionPerformed(evt);
            }
        });

        btnModificarFechaVenta.setText("Aceptar");
        btnModificarFechaVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarFechaVentaActionPerformed(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesProductos/lupa.png"))); // NOI18N

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel25.setText("Eliminar      /  Modificar   /  Cambiar");

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRound2Layout.createSequentialGroup()
                        .addComponent(btnEliminarNoVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCambiarNoAsesor, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCambiarCampana, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane1)
                        .addGroup(panelRound2Layout.createSequentialGroup()
                            .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel16)
                                .addGroup(panelRound2Layout.createSequentialGroup()
                                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnModificarFechaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(panelRound2Layout.createSequentialGroup()
                                    .addComponent(txtIdVentaU1, javax.swing.GroupLayout.PREFERRED_SIZE, 642, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jLabel2))
                                .addGroup(panelRound2Layout.createSequentialGroup()
                                    .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(panelRound2Layout.createSequentialGroup()
                                            .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addGap(137, 137, 137))
                                        .addGroup(panelRound2Layout.createSequentialGroup()
                                            .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(panelRound2Layout.createSequentialGroup()
                                                    .addGap(6, 6, 6)
                                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(panelRound2Layout.createSequentialGroup()
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel22)
                                        .addGroup(panelRound2Layout.createSequentialGroup()
                                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(panelRound2Layout.createSequentialGroup()
                                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(btnAplicarDescuentoG, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGap(16, 16, 16)))
                    .addComponent(jLabel20))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelRound2Layout.setVerticalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRound2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEliminarNoVenta)
                            .addComponent(btnCambiarNoAsesor)
                            .addComponent(btnCambiarCampana))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel16))
                    .addGroup(panelRound2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAplicarDescuentoG))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificarFechaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(51, 51, 51)
                .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtIdVentaU1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRound2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarNoVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarNoVentaActionPerformed
        if (jTextField1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay Venta a eliminar.");
        } else {
            conexion.eliminarVenta(jTextField1.getText());
            JOptionPane.showMessageDialog(this,"Venta eliminada con exito");

        }

    }//GEN-LAST:event_btnEliminarNoVentaActionPerformed

    private void txtIdVentaU1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdVentaU1ActionPerformed
 

    }//GEN-LAST:event_txtIdVentaU1ActionPerformed

    private void txtIdVentaU1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdVentaU1KeyReleased
        filtro(txtIdVentaU1.getText(), TablaVenta);
    }//GEN-LAST:event_txtIdVentaU1KeyReleased

    private void btnCambiarNoAsesorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarNoAsesorActionPerformed
        if (jTextField1.getText().isEmpty() || jTextField2.getText().isEmpty()) {
            // Muestra un mensaje si alguno de los campos está vacío
            JOptionPane.showMessageDialog(this, "Necesito los datos para modificar el número de un asesor en una venta");
        } else {
            try {
                // Intenta convertir los textos a números
                String idVenta = jTextField1.getText();
                int idAsesor = Integer.parseInt(jTextField2.getText());

                // Llama al método para cambiar el asesor en la venta
                boolean resultado = conexion.cambiarAsesorEnVenta(idVenta, idAsesor);

                if (!resultado) {
                    // Mensaje si el cambio no fue exitoso
                    JOptionPane.showMessageDialog(this, "No se pudo modificar el asesor en la venta");
                }
            } catch (NumberFormatException e) {
                // Maneja el error si los textos no son números
                JOptionPane.showMessageDialog(this, "Por favor, ingrese números válidos en ambos campos");
            }
        }
    }//GEN-LAST:event_btnCambiarNoAsesorActionPerformed

    private void btnCambiarCampanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarCampanaActionPerformed
        if (jTextField1.getText().isEmpty() || jTextField3.getText().isEmpty()) {
            // Muestra un mensaje si alguno de los campos está vacío
            JOptionPane.showMessageDialog(this, "Necesito los datos para modificar la campaña en una venta");
        } else {
            try {
                // Intenta convertir los textos a números
                String idVenta = jTextField1.getText();
                int idCampana = Integer.parseInt(jTextField3.getText());

                // Llama al método para cambiar el asesor en la venta
                boolean resultado = conexion.cambiarCampanaEnVenta(idVenta, idCampana);

                if (!resultado) {
                    // Mensaje si el cambio no fue exitoso
                    JOptionPane.showMessageDialog(this, "No se pudo modificar la campaña en la venta");
                }
            } catch (NumberFormatException e) {
                // Maneja el error si los textos no son números
                JOptionPane.showMessageDialog(this, "Por favor, ingrese números válidos en ambos campos");
            }
        }
    }//GEN-LAST:event_btnCambiarCampanaActionPerformed

    private void btnAplicarDescuentoGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAplicarDescuentoGActionPerformed
       if (jTextField5.getText().isEmpty() || jTextField6.getText().isEmpty()) {
    JOptionPane.showMessageDialog(this, "Necesito los datos para aplicar un descuento en una venta.");
} else {
    try {
        int noVenta = Integer.parseInt(jTextField5.getText());
        int descuento = Integer.parseInt(jTextField6.getText());
        aplicarDescuentoVenta(noVenta, descuento);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Por favor, ingresa números válidos.");
    }
}
    }//GEN-LAST:event_btnAplicarDescuentoGActionPerformed

    private void btnModificarFechaVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarFechaVentaActionPerformed
        if(jTextField4.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Necesito un numero de Venta valido.");
        }else{
            try{
                //Intenta convertir las cadenas necesarias
                String idVenta =jTextField4.getText();
                String anho=jComboBox1.getSelectedItem().toString();
                String mes=jComboBox2.getSelectedItem().toString();
                String dia=jComboBox3.getSelectedItem().toString();
                //llama el metodo necesario para cambiar la fecha
                boolean resultado =conexion.cambiarFechaVenta(idVenta, anho, mes, dia);
                
                if(!resultado){
                    JOptionPane.showMessageDialog(this,"No se pudo modificar la fecha de la venta verifica los datos porfavor.");
                }
            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(this, "Porfavor, Ingrese números validos en ambos campos");
            }
        }
    }//GEN-LAST:event_btnModificarFechaVentaActionPerformed
    public void filtro(String consulta, JTable Tabla) {
        DefaultTableModel modelo = (DefaultTableModel) Tabla.getModel();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<>(modelo);
        Tabla.setRowSorter(tr);
        Pattern patron = Pattern.compile(consulta, Pattern.CASE_INSENSITIVE);
        Matcher matcher = patron.matcher(consulta);
        //tr.setRowFilter(RowFilter.regexFilter(consulta));

        if (consulta.trim().length() == 0) {
            tr.setRowFilter(null);
        } else {
            try {
                // Crear un filtro que no distinga mayúsculas y minúsculas
                RowFilter<Object, Object> filtro = RowFilter.regexFilter("(?i)" + consulta);
                tr.setRowFilter(filtro);
            } catch (java.util.regex.PatternSyntaxException ex) {
                // Manejar error si el patrón de filtro es inválido
                showMessageDialog(null,
                        "Error en el filtro: " + ex.getMessage(),
                        "Error de filtro",
                        JOptionPane.ERROR_MESSAGE);
            }
        };
    }
    public void aplicarDescuentoVenta(int noVenta, int descuentoPorcentaje) {
    try {
        if (conn == null || conn.isClosed()) {
            conn = conexion.conectar();
        }

        // Convertir el descuento de entero a decimal
        double descuentoDecimal = descuentoPorcentaje / 100.0;

        // Obtener el total actual de la venta
        String sqlObtenerTotalVenta = "SELECT Total FROM Ventas WHERE idVenta = ?";
        PreparedStatement pstObtenerTotalVenta = conn.prepareStatement(sqlObtenerTotalVenta);
        pstObtenerTotalVenta.setInt(1, noVenta);
        ResultSet rsTotalVenta = pstObtenerTotalVenta.executeQuery();

        double totalActual = 0;
        if (rsTotalVenta.next()) {
            totalActual = rsTotalVenta.getDouble("Total");
        }

        // Calcular el nuevo total con descuento
        double totalConDescuento = totalActual * (1 - descuentoDecimal);

        // Actualizar la venta con el nuevo total y el descuento aplicado
        String sqlActualizarVentaConDescuento = "UPDATE Ventas SET Total = ?, Descuento = ? WHERE idVenta = ?";
        PreparedStatement pstActualizarVentaConDescuento = conn.prepareStatement(sqlActualizarVentaConDescuento);
        pstActualizarVentaConDescuento.setDouble(1, totalConDescuento);
        pstActualizarVentaConDescuento.setDouble(2, descuentoDecimal);
        pstActualizarVentaConDescuento.setInt(3, noVenta);
        pstActualizarVentaConDescuento.executeUpdate();

        JOptionPane.showMessageDialog(this, "Venta actualizada con descuento aplicado.");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al aplicar descuento a la venta: " + e.getMessage());
    }
}

   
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ModificarVenta1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ModificarVenta1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ModificarVenta1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ModificarVenta1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                ModificarVenta1 dialog = new ModificarVenta1(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaVenta;
    private javax.swing.JButton btnAplicarDescuentoG;
    private javax.swing.JButton btnCambiarCampana;
    private javax.swing.JButton btnCambiarNoAsesor;
    private javax.swing.JButton btnEliminarNoVenta;
    private javax.swing.JButton btnModificarFechaVenta;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private PanelRound panelRound2;
    private javax.swing.JTextField txtIdVentaU1;
    // End of variables declaration//GEN-END:variables
}
