/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

//Quibo puto
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.JTableHeader;
import javax.swing.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author kevin
 */
public class Ventana extends javax.swing.JFrame {

    Config base = new Config();
    DefaultTableModel m = new DefaultTableModel();
    Config configuracion;

    ConexionBD conexion = new ConexionBD();
    Connection conn;
    DefaultTableModel modelo;
    Statement st;
    ResultSet rs;

    DefaultTableModel modeloCamp;
    DefaultTableModel modeloVenta;
    DefaultTableModel modeloProducto;

    private static Connection con;
    Metodos_sql metodos = new Metodos_sql();

    /**
     * Creates new form Ventana
     */
    //Version presentada con silvia creada desde desktopKevin
    public Ventana() {

        UIManager.put("Button.background", new Color(29, 185, 84));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("ButtonUI", "javax.swing.plaf.basic.BasicButtonUI");  // Evitar el efecto de resaltado en el botón
        UIManager.put("ComboBox.background", new Color(29, 185, 84));
        UIManager.put("TextField.background", new Color(240, 240, 240));
        UIManager.put("Label.foreground", Color.BLACK);  // Color de la letra de las etiquetas

        //Edicion del frame
        setTitle("Yves Rocher");
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                redimensionarPaneles();
            }
        });

        //////fin de la edicion del frame
        initComponents();

        txtDescuento.setVisible(false);

        modelo = (DefaultTableModel) TablaAsesor.getModel();
        modeloCamp = (DefaultTableModel) TablaCamp.getModel();
        modeloVenta = (DefaultTableModel) TablaVenta.getModel();
        modeloProducto = (DefaultTableModel) TablaProducto1.getModel();

        MostrarBD();
        MostrarCampBD();
        MostrarProducto();
        MostrarVenta();
    }

    public Color getColorDelPanel() {
        return panelRound1.getBackground();
    }

    public void MostrarProducto() {
        String sql = "Select *From Productos";
        conn = conexion.conectar();
        System.out.println(sql);
        String[] datos = new String[3];
        try {
            st = conn.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                modelo.addRow(datos);
            }
            TablaProducto1.setModel(modelo);
        } catch (SQLException error) {
            System.out.println("Error en Mostrar Tabla" + error);
        }
    }

    public void MostrarBD() {
        String sql = "SELECT * FROM Asesores";
        conn = conexion.conectar();
        System.out.println(sql);
        String[] datos = new String[2];
        try {
            st = conn.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                modelo.addRow(datos);
            }
            TablaAsesor.setModel(modelo);
        } catch (SQLException error) {
            System.out.println("Error en Mostrar Tabla" + error);
        }
    }//MostrarDatos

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

    private void redimensionarPaneles() {
        int ancho = getWidth() / 2 - 15; // 15 es el espacio entre los paneles
        int alto = getHeight() - 30; // 30 es el espacio superior e inferior

        // Limitar el tamaño mínimo de los paneles
        ancho = Math.max(ancho, 50);
        alto = Math.max(alto, 50);

        panelRound1.setPreferredSize(new Dimension(ancho, alto));

        revalidate();
        repaint();
    }

    public void limpiar() {
        modelo.setRowCount(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRound1 = new PanelRound();
        tabbedPaneCustom1 = new PanelTabla.TabbedPaneCustom();
        Venta = new javax.swing.JPanel();
        txtIdVentaU1 = new javax.swing.JTextField();
        AddVenta = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        txtNoVenta = new javax.swing.JTextField();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        txtNumeroCliente = new javax.swing.JTextField();
        txtDescuento = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaVenta = new javax.swing.JTable();
        txtCampaña = new javax.swing.JTextField();
        ChAgregar = new javax.swing.JCheckBox();
        jLabel13 = new javax.swing.JLabel();
        ActVenta = new javax.swing.JButton();
        ActVenta1 = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        btnActualizarTabla = new javax.swing.JButton();
        Cliente = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaAsesor = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        txtAsesor = new javax.swing.JLabel();
        txtNombre = new javax.swing.JLabel();
        txtNombreA = new javax.swing.JTextField();
        txtNoAsesor = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        txtIdVentaU2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        Campana = new javax.swing.JPanel();
        btnAgregarCamp = new javax.swing.JButton();
        txtIdVentaU3 = new javax.swing.JTextField();
        txtCamp = new javax.swing.JLabel();
        txtNombre1 = new javax.swing.JLabel();
        txtNombre2 = new javax.swing.JLabel();
        NoCamp = new javax.swing.JTextField();
        comboBoxAnio1 = new javax.swing.JComboBox<>();
        comboBoxAnio2 = new javax.swing.JComboBox<>();
        comboBoxMes2 = new javax.swing.JComboBox<>();
        comboBoxMes1 = new javax.swing.JComboBox<>();
        comboBoxDia1 = new javax.swing.JComboBox<>();
        comboBoxDia2 = new javax.swing.JComboBox<>();
        btnModificarCamp2 = new javax.swing.JButton();
        btnModificarCamp1 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        TablaCamp = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        Producto = new javax.swing.JPanel();
        txtIdVentaU4 = new javax.swing.JTextField();
        txtCodigoProducto = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        AgregarProducto = new javax.swing.JButton();
        txtCodigo = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        btnActualizarProducto = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        TablaProducto1 = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        Tinto = new javax.swing.JCheckBox();
        Verde = new javax.swing.JCheckBox();
        Azul = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBounds(new java.awt.Rectangle(45, 45, 45, 45));

        panelRound1.setBackground(new java.awt.Color(5, 131, 62));
        panelRound1.setFocusable(false);

        tabbedPaneCustom1.setFont(new java.awt.Font("Javanese Text", 3, 14)); // NOI18N
        tabbedPaneCustom1.setSelectedColor(new java.awt.Color(131, 193, 119));
        tabbedPaneCustom1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabbedPaneCustom1MouseClicked(evt);
            }
        });

        Venta.setBackground(new java.awt.Color(255, 255, 255));
        Venta.setPreferredSize(new java.awt.Dimension(876, 628));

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

        AddVenta.setFont(new java.awt.Font("Javanese Text", 1, 15)); // NOI18N
        AddVenta.setText("Agregar Venta");
        AddVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddVentaActionPerformed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel16.setText("Fecha de la venta");

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024", "2025", "2026", "2027", "2028", "2030" }));

        txtNoVenta.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtNoVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNoVentaActionPerformed(evt);
            }
        });

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));

        jComboBox3.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        txtNumeroCliente.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        txtDescuento.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtDescuento.setAutoscrolls(false);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel17.setText("No.Venta");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel18.setText("¿Deseas Aplicar un Descuento?");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel19.setText("No.Campaña");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel20.setText("No. Asesor");

        TablaVenta.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No. Venta", "No. Asesor", "No. Campaña", "Fecha De La Venta", "Descuento", "Total"
            }
        ));
        jScrollPane1.setViewportView(TablaVenta);

        txtCampaña.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtCampaña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCampañaActionPerformed(evt);
            }
        });

        ChAgregar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        ChAgregar.setText("Agregar");
        ChAgregar.setEnabled(false);
        ChAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChAgregarActionPerformed(evt);
            }
        });

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/src/ImagenesProductos/unnamed (2).png"))); // NOI18N

        ActVenta.setFont(new java.awt.Font("Javanese Text", 1, 15)); // NOI18N
        ActVenta.setText("Modificar Venta");
        ActVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ActVentaActionPerformed(evt);
            }
        });

        ActVenta1.setFont(new java.awt.Font("Javanese Text", 1, 15)); // NOI18N
        ActVenta1.setText("Venta al detalle");
        ActVenta1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ActVenta1ActionPerformed(evt);
            }
        });

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesProductos/lupa.png"))); // NOI18N

        btnActualizarTabla.setFont(new java.awt.Font("Javanese Text", 1, 15)); // NOI18N
        btnActualizarTabla.setText("Actualizar");
        btnActualizarTabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarTablaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout VentaLayout = new javax.swing.GroupLayout(Venta);
        Venta.setLayout(VentaLayout);
        VentaLayout.setHorizontalGroup(
            VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(VentaLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(VentaLayout.createSequentialGroup()
                        .addComponent(txtIdVentaU1, javax.swing.GroupLayout.PREFERRED_SIZE, 466, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(VentaLayout.createSequentialGroup()
                        .addComponent(AddVenta)
                        .addGap(18, 18, 18)
                        .addComponent(ActVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(ActVenta1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnActualizarTabla))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 706, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(VentaLayout.createSequentialGroup()
                        .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(VentaLayout.createSequentialGroup()
                                .addGap(260, 260, 260)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(60, 60, 60)
                                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(VentaLayout.createSequentialGroup()
                                .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel19))
                                .addGap(18, 18, 18)
                                .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNumeroCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 331, Short.MAX_VALUE)
                                    .addComponent(txtCampaña)
                                    .addComponent(txtNoVenta)))
                            .addGroup(VentaLayout.createSequentialGroup()
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(ChAgregar))
                            .addComponent(txtDescuento, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(130, Short.MAX_VALUE))
        );
        VentaLayout.setVerticalGroup(
            VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtIdVentaU1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentaLayout.createSequentialGroup()
                        .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNoVenta, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtCampaña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNumeroCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(VentaLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(ChAgregar))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentaLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3))
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(14, 14, 14)
                .addGroup(VentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AddVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ActVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ActVenta1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );

        tabbedPaneCustom1.addTab("Venta", Venta);

        Cliente.setBackground(new java.awt.Color(255, 255, 255));

        jButton2.setFont(new java.awt.Font("Javanese Text", 1, 14)); // NOI18N
        jButton2.setText("Agregar Asesor");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        TablaAsesor.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaAsesor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No. Asesor", "Nombre"
            }
        ));
        jScrollPane2.setViewportView(TablaAsesor);

        jButton3.setFont(new java.awt.Font("Javanese Text", 1, 14)); // NOI18N
        jButton3.setText("Ver historial de compras");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        txtAsesor.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtAsesor.setText("No. Asesor");

        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtNombre.setText("Nombre");

        txtNombreA.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtNombreA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreAActionPerformed(evt);
            }
        });

        txtNoAsesor.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jButton4.setFont(new java.awt.Font("Javanese Text", 1, 14)); // NOI18N
        jButton4.setText("Modificar Asesor");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        txtIdVentaU2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtIdVentaU2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdVentaU2ActionPerformed(evt);
            }
        });
        txtIdVentaU2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdVentaU2KeyReleased(evt);
            }
        });

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesProductos/lupa.png"))); // NOI18N

        javax.swing.GroupLayout ClienteLayout = new javax.swing.GroupLayout(Cliente);
        Cliente.setLayout(ClienteLayout);
        ClienteLayout.setHorizontalGroup(
            ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ClienteLayout.createSequentialGroup()
                .addGap(306, 306, 306)
                .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txtNombreA, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre)
                            .addGroup(ClienteLayout.createSequentialGroup()
                                .addComponent(txtAsesor, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)
                                .addComponent(txtNoAsesor, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, ClienteLayout.createSequentialGroup()
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ClienteLayout.createSequentialGroup()
                .addComponent(txtIdVentaU2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(ClienteLayout.createSequentialGroup()
                .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ClienteLayout.createSequentialGroup()
                        .addGap(344, 344, 344)
                        .addComponent(jButton3))
                    .addGroup(ClienteLayout.createSequentialGroup()
                        .addGap(213, 213, 213)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 486, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(222, Short.MAX_VALUE))
        );
        ClienteLayout.setVerticalGroup(
            ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ClienteLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtIdVentaU2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ClienteLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(txtNoAsesor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ClienteLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAsesor, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addGroup(ClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(86, 86, 86))
        );

        tabbedPaneCustom1.addTab("Asesores", Cliente);

        Campana.setBackground(new java.awt.Color(255, 255, 255));

        btnAgregarCamp.setText("Agregar");
        btnAgregarCamp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarCampActionPerformed(evt);
            }
        });

        txtIdVentaU3.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtIdVentaU3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdVentaU3ActionPerformed(evt);
            }
        });
        txtIdVentaU3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdVentaU3KeyReleased(evt);
            }
        });

        txtCamp.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtCamp.setText("No. Campaña");

        txtNombre1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtNombre1.setText("Fecha Inicial de la campaña");

        txtNombre2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtNombre2.setText("Fecha Final de la campaña");

        NoCamp.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        comboBoxAnio1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024", "2025", "2026", "2027", "2028", "2029", "2030" }));

        comboBoxAnio2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2024", "2025", "2026", "2027", "2028", "2029", "2030" }));

        comboBoxMes2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));

        comboBoxMes1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));

        comboBoxDia1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        comboBoxDia2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        btnModificarCamp2.setText("Actualizar Tabla");
        btnModificarCamp2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarCamp2ActionPerformed(evt);
            }
        });

        btnModificarCamp1.setText("Modificar Campaña");
        btnModificarCamp1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarCamp1ActionPerformed(evt);
            }
        });

        TablaCamp.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaCamp.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No. Campaña", "Fecha inicio", "Fecha final", "Total generado"
            }
        ));
        jScrollPane4.setViewportView(TablaCamp);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesProductos/lupa.png"))); // NOI18N

        javax.swing.GroupLayout CampanaLayout = new javax.swing.GroupLayout(Campana);
        Campana.setLayout(CampanaLayout);
        CampanaLayout.setHorizontalGroup(
            CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CampanaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CampanaLayout.createSequentialGroup()
                        .addComponent(txtIdVentaU3, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(153, 153, 153))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CampanaLayout.createSequentialGroup()
                        .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNombre1)
                            .addComponent(txtCamp, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombre2, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(26, 26, 26)
                        .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(NoCamp, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(comboBoxAnio2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(CampanaLayout.createSequentialGroup()
                                    .addComponent(comboBoxAnio1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(28, 28, 28)
                                    .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(comboBoxMes1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(comboBoxMes2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(29, 29, 29)
                                    .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(comboBoxDia1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(comboBoxDia2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(227, 227, 227))
                    .addGroup(CampanaLayout.createSequentialGroup()
                        .addComponent(btnAgregarCamp, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnModificarCamp1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnModificarCamp2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addGroup(CampanaLayout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 715, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 130, Short.MAX_VALUE))
        );
        CampanaLayout.setVerticalGroup(
            CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CampanaLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(txtIdVentaU3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NoCamp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCamp, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CampanaLayout.createSequentialGroup()
                        .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxAnio2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxMes2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxDia2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(comboBoxDia1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(comboBoxMes1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(comboBoxAnio1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(CampanaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarCamp)
                    .addComponent(btnModificarCamp1)
                    .addComponent(btnModificarCamp2))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(125, Short.MAX_VALUE))
        );

        tabbedPaneCustom1.addTab("Campaña", Campana);

        Producto.setBackground(new java.awt.Color(255, 255, 255));

        txtIdVentaU4.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        txtIdVentaU4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdVentaU4ActionPerformed(evt);
            }
        });
        txtIdVentaU4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdVentaU4KeyReleased(evt);
            }
        });

        txtCodigoProducto.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel4.setText("id producto");

        jLabel12.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel12.setText("Precio Unitario");

        txtPrecio.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel11.setText("Descripcion");

        txtDescripcion.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N

        AgregarProducto.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        AgregarProducto.setText("Agregar");
        AgregarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarProductoActionPerformed(evt);
            }
        });

        txtCodigo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel10.setText("id que reemplezara al anterior");

        btnActualizarProducto.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        btnActualizarProducto.setText("Actualizar");
        btnActualizarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarProductoActionPerformed(evt);
            }
        });

        TablaProducto1.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaProducto1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No. Producto", "Descipcion", "Precio"
            }
        ));
        jScrollPane5.setViewportView(TablaProducto1);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesProductos/lupa.png"))); // NOI18N

        javax.swing.GroupLayout ProductoLayout = new javax.swing.GroupLayout(Producto);
        Producto.setLayout(ProductoLayout);
        ProductoLayout.setHorizontalGroup(
            ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProductoLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(txtIdVentaU4, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(146, 146, 146))
            .addGroup(ProductoLayout.createSequentialGroup()
                .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ProductoLayout.createSequentialGroup()
                        .addGap(264, 264, 264)
                        .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel11)
                                .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10)
                                .addGroup(ProductoLayout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtCodigoProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(ProductoLayout.createSequentialGroup()
                                .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(ProductoLayout.createSequentialGroup()
                        .addGap(353, 353, 353)
                        .addComponent(AgregarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(ProductoLayout.createSequentialGroup()
                        .addGap(115, 115, 115)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 634, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(ProductoLayout.createSequentialGroup()
                        .addGap(353, 353, 353)
                        .addComponent(btnActualizarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(172, Short.MAX_VALUE))
        );
        ProductoLayout.setVerticalGroup(
            ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProductoLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(txtIdVentaU4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtCodigoProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AgregarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addGroup(ProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnActualizarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        tabbedPaneCustom1.addTab("Producto", Producto);

        Verde.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VerdeActionPerformed(evt);
            }
        });

        Azul.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AzulActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelRound1Layout = new javax.swing.GroupLayout(panelRound1);
        panelRound1.setLayout(panelRound1Layout);
        panelRound1Layout.setHorizontalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabbedPaneCustom1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Azul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Verde)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Tinto)
                .addGap(26, 26, 26))
        );
        panelRound1Layout.setVerticalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Tinto)
                    .addComponent(Verde)
                    .addComponent(Azul))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabbedPaneCustom1, javax.swing.GroupLayout.PREFERRED_SIZE, 613, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRound1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    ///////////////////////////////////////////////////////////////////////////////////
    //Sobre Productos

    public void AgregarProducto() {
        String Codigo = txtCodigo.getText();
        String PrecioBase = txtPrecio.getText();
        String Descripcion = txtDescripcion.getText();
        if (Codigo.isEmpty() || PrecioBase.isEmpty() || Descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa los datos porfavor.");
            return;
        }
        try {
            // Asegurarse de que la conexión a la base de datos esté abierta
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }
            // Insertar el nuevo producto
            String sql = "INSERT Into Productos (Codigo, Descripcion,PrecioBase) VALUES (?, ?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, Codigo);
            pst.setString(2, Descripcion);
            pst.setString(3, PrecioBase);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Nuevo Producto registrado con éxito.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public void BuscarProducto() {
        String Codigo = txtCodigo.getText();
        String PrecioBase = txtPrecio.getText();
        String Descripcion = txtDescripcion.getText();
        if (Codigo.isEmpty() || PrecioBase.isEmpty() || Descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa los datos porfavor.");
            return;
        }
        try {
            // Asegurarse de que la conexión a la base de datos esté abierta
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }
            // Insertar el nuevo producto
            String sql = "INSERT Into Productos (Codigo, Descripcion,PrecioBase) VALUES (?, ?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, Codigo);
            pst.setString(2, Descripcion);
            pst.setString(3, PrecioBase);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Nuevo Producto registrado con éxito.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public void ActualizarProducto() {
        String Codigo = txtCodigo.getText();
        String PrecioBase = txtPrecio.getText();
        String Descripcion = txtDescripcion.getText();
        String CodigoAntes = txtCodigoProducto.getText();

        // Validar que los campos de código y precio base no estén vacíos
        if (Codigo.isEmpty() || PrecioBase.isEmpty() || CodigoAntes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa los campos de código, precio y código anterior.");
            return;
        }

        try {
            // Validar que Codigo, PrecioBase y CodigoAntes sean numéricos
            int codigoInt = Integer.parseInt(Codigo);
            double precioBaseDouble = Double.parseDouble(PrecioBase);
            int codigoAntesInt = Integer.parseInt(CodigoAntes);

            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            // Preparar y ejecutar la sentencia SQL para actualizar el producto
            String sql = "UPDATE Productos SET Codigo = ?, Descripcion = ?, PrecioBase = ? WHERE Codigo = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, codigoInt);
            pst.setString(2, Descripcion);
            pst.setDouble(3, precioBaseDouble);
            pst.setInt(4, codigoAntesInt);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "La actualización del producto fue un éxito.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

///////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void Insertar() {
        String idAsesor = txtNoAsesor.getText();
        String NombreAsesor = txtNombreA.getText();
// Determinar el estado
        int estado;
        if (idAsesor.isEmpty() && NombreAsesor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Falta Que agregues Algo...");
        } else if (NombreAsesor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Falta un Nombre.");
        } else if (idAsesor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Falta un Numero Para identificar al nuevo :).");
        } else {

            try {
                // Asegurarse de que la conexión a la base de datos esté abierta
                if (conn == null || conn.isClosed()) {
                    conn = conexion.conectar();
                }

                // Insertar el nuevo asesor
                String sql = "INSERT INTO Asesores (idAsesor, Nombre) VALUES (?, ?)";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, idAsesor);
                pst.setString(2, NombreAsesor);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Nuevo asesor registrado con éxito.");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    public void InsertarVentaSinCampana() {
        String idVenta = txtNoVenta.getText();
        String idAsesor = txtNumeroCliente.getText();
        String FechaVenta
                = jComboBox1.getSelectedItem().toString() + "-"
                + jComboBox2.getSelectedItem().toString() + "-"
                + jComboBox3.getSelectedItem().toString();
        String descuento = txtDescuento.getText();
        try {
            // Asegurarse de que la conexión a la base de datos esté abierta
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            // Insertar el nuevo asesor
//                String sql1 = "INSERT INTO Ventas (idVenta, idAsesor,numCampaña, FechaVenta, Descuento, Total) VALUES(?,?,?, ?, ?,?);";
//                if(numCampana.isEmpty()){
            String sql = "INSERT INTO Ventas (idVenta, idAsesor, FechaVenta, Descuento, Total) VALUES(?,?,?, ?, ?);";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, idVenta);
            pst.setString(2, idAsesor);
//                pst.setString(3, numCampana);
            pst.setString(3, FechaVenta);
            pst.setString(4, descuento);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Nueva Venta registrado con éxito.");
//                }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public void InsertarVenta() {
        String idVenta = txtNoVenta.getText();
        String idAsesor = txtNumeroCliente.getText();
        String fechaVenta = jComboBox1.getSelectedItem().toString() + "-"
                + jComboBox2.getSelectedItem().toString() + "-"
                + jComboBox3.getSelectedItem().toString(); // Asegúrate del orden correcto de día, mes, año

        // Validar el caso de que si la cadena es nula, el descuento es 0
        String descuento = txtDescuento.getText();
        BigDecimal total = BigDecimal.ZERO; // Inicializar total con 0

        String numCampaña = (txtCampaña.getText().isEmpty()) ? null : txtCampaña.getText();

        try {
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            String sql = "INSERT INTO Ventas (idVenta, idAsesor, numCampaña, FechaVenta, Descuento, Total) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, idVenta);
            pst.setString(2, idAsesor);
            pst.setString(3, numCampaña);
            pst.setString(4, fechaVenta);
            pst.setString(5, descuento);
            pst.setBigDecimal(6, total);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Nueva Venta registrada con éxito.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public void InsertarVentaSinDescuento() {
        String idVenta = txtNoVenta.getText();
        String idAsesor = txtNumeroCliente.getText();
        String fechaVenta = jComboBox1.getSelectedItem().toString() + "-"
                + jComboBox2.getSelectedItem().toString() + "-"
                + jComboBox3.getSelectedItem().toString(); // Asegúrate del orden correcto de día, mes, año

        // Validar el caso de que si la cadena es nula, el descuento es 0
        String descuento = "" + "0";
        BigDecimal total = BigDecimal.ZERO; // Inicializar total con 0

        String numCampaña = (txtCampaña.getText().isEmpty()) ? null : txtCampaña.getText();

        try {
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            String sql = "INSERT INTO Ventas (idVenta, idAsesor, numCampaña, FechaVenta, Descuento, Total) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, idVenta);
            pst.setString(2, idAsesor);
            pst.setString(3, numCampaña);
            pst.setString(4, fechaVenta);
            pst.setString(5, descuento);
            pst.setBigDecimal(6, total);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Nueva Venta registrada con éxito.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public void ActualizarVenta() {
        String idVenta = txtNoVenta.getText();
        String idAsesor = txtNumeroCliente.getText();
        String fechaVenta = jComboBox1.getSelectedItem().toString() + "-"
                + jComboBox2.getSelectedItem().toString() + "-"
                + jComboBox3.getSelectedItem().toString(); // Asegúrate del orden correcto de día, mes, año

        // Validar el caso de que si la cadena es nula, el descuento es 0
        String descuento = txtDescuento.getText();
        BigDecimal total = BigDecimal.ZERO; // Inicializar total con 0

        String numCampaña = (txtCampaña.getText().isEmpty()) ? null : txtCampaña.getText();

        try {
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            // Actualizar la venta existente
            String sql = "UPDATE Ventas SET idAsesor = ?, numCampaña = ?, FechaVenta = ?, Descuento = ?, Total = ? WHERE idVenta = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, idAsesor);
            pst.setString(2, numCampaña);
            pst.setString(3, fechaVenta);
            pst.setString(4, descuento);
            pst.setBigDecimal(5, total);
            pst.setString(6, idVenta);

            int filasAfectadas = pst.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(this, "Venta actualizada con éxito.");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la venta con el ID proporcionado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private String validarDatosVenta() {
        StringBuilder errores = new StringBuilder();

        if (conexion.existeVenta(txtNoVenta.getText())) {
            errores.append("Error: Ya existe una venta con ese número.\n");
        }
        if (conexion.existeAsesor(txtNumeroCliente.getText())) {
            errores.append("Error: No existe ese asesor con ese número.\n");
        }

        // Aquí puedes añadir más validaciones como la de la campaña y la fecha
        return errores.toString();
    }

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

    public BigDecimal obtenerTotalVenta(String idVenta) {
        BigDecimal total = BigDecimal.ZERO;
        String sql = "SELECT Total FROM Ventas WHERE idVenta = ?";

        try (Connection conn = conexion.conectar();
                PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, idVenta);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    total = rs.getBigDecimal("Total");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al obtener el total de la venta: " + e.getMessage());
        }
        return total;
    }
     public void actualizarTotalesVentas() {
    try {
        if (conn == null || conn.isClosed()) {
            conn = conexion.conectar();
        }

        // Obtener todos los idVenta únicos
        String sqlObtenerIdVentas = "SELECT DISTINCT idVenta FROM Ventas";
        PreparedStatement pstObtenerIdVentas = conn.prepareStatement(sqlObtenerIdVentas);
        ResultSet rsIdVentas = pstObtenerIdVentas.executeQuery();

        while (rsIdVentas.next()) {
            String idVenta = rsIdVentas.getString("idVenta");

            // Obtener el descuento aplicado (si existe) para la venta
            String sqlObtenerDescuento = "SELECT Descuento FROM Ventas WHERE idVenta = ?";
            PreparedStatement pstObtenerDescuento = conn.prepareStatement(sqlObtenerDescuento);
            pstObtenerDescuento.setString(1, idVenta);
            ResultSet rsDescuento = pstObtenerDescuento.executeQuery();

            double descuento = 0;
            if (rsDescuento.next()) {
                descuento = rsDescuento.getDouble("Descuento");
            }

            // Calcular el total de la venta teniendo en cuenta el descuento
            String sqlCalcularTotal = "SELECT SUM(PrecioVenta * Cantidad) AS Total FROM DetalleVentas WHERE idVenta = ?";
            PreparedStatement pstCalcularTotal = conn.prepareStatement(sqlCalcularTotal);
            pstCalcularTotal.setString(1, idVenta);
            ResultSet rsTotal = pstCalcularTotal.executeQuery();

            double total = 0;
            if (rsTotal.next()) {
                total = rsTotal.getDouble("Total");
            }

            // Aplicar descuento al total
            total -= total * descuento;

            // Actualizar la tabla de ventas con el nuevo total
            String sqlActualizarVenta = "UPDATE Ventas SET Total = ? WHERE idVenta = ?";
            PreparedStatement pstActualizarVenta = conn.prepareStatement(sqlActualizarVenta);
            pstActualizarVenta.setDouble(1, total);
            pstActualizarVenta.setString(2, idVenta);
            pstActualizarVenta.executeUpdate();
        }

        JOptionPane.showMessageDialog(this, "Todos los totales de ventas han sido actualizados con éxito.");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al actualizar los totales de ventas: " + e.getMessage());
    }
}

  public void aplicarDescuentosVentas() {
    try {
        if (conn == null || conn.isClosed()) {
            conn = conexion.conectar();
        }

        // Obtener todas las ventas donde el descuento aún no se ha aplicado
        String sqlObtenerVentas = "SELECT idVenta, Total, Descuento FROM Ventas WHERE DescuentoAplicado = false";
        PreparedStatement pstObtenerVentas = conn.prepareStatement(sqlObtenerVentas);
        ResultSet rsVentas = pstObtenerVentas.executeQuery();

        while (rsVentas.next()) {
            String idVenta = rsVentas.getString("idVenta");
            double totalOriginal = rsVentas.getDouble("Total");
            double descuento = rsVentas.getDouble("Descuento") / 100; // Convertir a porcentaje

            // Calcular el nuevo total después del descuento
            double totalConDescuento = totalOriginal * (1 - descuento);

            // Actualizar la tabla de ventas con el total después del descuento y marcar el descuento como aplicado
            String sqlActualizarVenta = "UPDATE Ventas SET Total = ?, DescuentoAplicado = true WHERE idVenta = ?";
            PreparedStatement pstActualizarVenta = conn.prepareStatement(sqlActualizarVenta);
            pstActualizarVenta.setDouble(1, totalConDescuento);
            pstActualizarVenta.setString(2, idVenta);
            pstActualizarVenta.executeUpdate();
        }

        JOptionPane.showMessageDialog(this, "Descuentos aplicados con éxito a las ventas pendientes.");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al aplicar descuentos a las ventas: " + e.getMessage());
    }
}

    private void AzulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AzulActionPerformed
        Color colorVerde = Color.decode("#05833E");
        Color Azulb = Color.decode("#0066CC");

        if (Azul.isSelected()) {
            // Cambia el color del JPanel y los botones cuando el checkbox está seleccionado
            panelRound1.setBackground(Azulb);
            UIManager.put("Button.background", Color.BLUE);
            UIManager.put("Button.foreground", Color.WHITE);
            SwingUtilities.updateComponentTreeUI(panelRound1); // Actualiza la interfaz de usuario para reflejar los cambios
        } else {
            // Restablece los colores originales cuando el checkbox no está seleccionado
            panelRound1.setBackground(null); // O el color original del panel
            UIManager.put("Button.background", new Color(29, 185, 84));
            UIManager.put("Button.foreground", colorVerde);
            SwingUtilities.updateComponentTreeUI(panelRound1); // Actualiza la interfaz de usuario para reflejar los cambios
        }
    }//GEN-LAST:event_AzulActionPerformed

    private void VerdeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VerdeActionPerformed
        Color colorVerde = Color.decode("#05833E");
        if (Azul.isSelected()) {
            // Cambia el color del JPanel y los botones cuando el checkbox está seleccionado
            panelRound1.setBackground(Color.WHITE);
            UIManager.put("Button.background", Color.WHITE);
            UIManager.put("Button.foreground", Color.WHITE);
            SwingUtilities.updateComponentTreeUI(panelRound1); // Actualiza la interfaz de usuario para reflejar los cambios
        } else {
            // Restablece los colores originales cuando el checkbox no está seleccionado
            panelRound1.setBackground(colorVerde); // O el color original del panel
            UIManager.put("Button.background", new Color(29, 185, 84));
            UIManager.put("Button.foreground", Color.white);
            SwingUtilities.updateComponentTreeUI(panelRound1); // Actualiza la interfaz de usuario para reflejar los cambios
        }

    }//GEN-LAST:event_VerdeActionPerformed

    private void tabbedPaneCustom1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabbedPaneCustom1MouseClicked

    }//GEN-LAST:event_tabbedPaneCustom1MouseClicked

    private void txtIdVentaU2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdVentaU2KeyReleased
        // TODO add your handling code here:
        filtro(txtIdVentaU2.getText(), TablaAsesor);
    }//GEN-LAST:event_txtIdVentaU2KeyReleased

    private void txtIdVentaU2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdVentaU2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdVentaU2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txtNombreAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreAActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        limpiar();
        Insertar();
        MostrarBD();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void ActVenta1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ActVenta1ActionPerformed
        // TODO add your handling code here:
        /* limpiar();
        InsertarVenta();
        AgregarVenta venta =new AgregarVenta(this,rootPaneCheckingEnabled);
        venta.setVisible(true);
        MostrarVenta();*/
        limpiarVenta();
        AgregarVenta venta = new AgregarVenta(this, rootPaneCheckingEnabled);
        venta.setVisible(true);
        MostrarVenta();
    }//GEN-LAST:event_ActVenta1ActionPerformed

    private void ActVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ActVentaActionPerformed

        
        limpiarVenta();
        ModificarVenta1 mv=new ModificarVenta1(this,rootPaneCheckingEnabled);
        mv.setVisible(true);
        MostrarVenta();
      
        
        
      
    }//GEN-LAST:event_ActVentaActionPerformed

    private void ChAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChAgregarActionPerformed
        // TODO add your handling code here:
        if (ChAgregar.isSelected()) {
            txtDescuento.setVisible(true); // Mostrar el JTextField si el JCheckBox está seleccionado

        } else {
            txtDescuento.setVisible(false);

        }
    }//GEN-LAST:event_ChAgregarActionPerformed

    private void txtCampañaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCampañaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCampañaActionPerformed

    private void txtNoVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNoVentaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNoVentaActionPerformed

    private void AddVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddVentaActionPerformed
        limpiarVenta();
        String mensajeError = validarDatosVenta();

        // Si hay errores, mostrarlos y detener el proceso
        if (!mensajeError.isEmpty()) {
            JOptionPane.showMessageDialog(null, mensajeError, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // No hay errores, proceder con la inserción de la venta
        if (txtDescuento.getText().isEmpty()) {
            InsertarVentaSinDescuento();
        } else {
            InsertarVenta();
        }
       
        // Limpieza después de la inserción
        limpiarA();
 MostrarVenta();
        //1699266

    }//GEN-LAST:event_AddVentaActionPerformed

    private void txtIdVentaU1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdVentaU1KeyReleased
        filtro(txtIdVentaU1.getText(), TablaVenta);
    }//GEN-LAST:event_txtIdVentaU1KeyReleased

    private void txtIdVentaU1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdVentaU1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdVentaU1ActionPerformed

    private void btnAgregarCampActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarCampActionPerformed
        limpiarCamp();

        InsertarCamp();
        MostrarCampBD();
    }//GEN-LAST:event_btnAgregarCampActionPerformed

    private void txtIdVentaU3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdVentaU3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdVentaU3ActionPerformed

    private void txtIdVentaU3KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdVentaU3KeyReleased
        // TODO add your handling code here:
        filtro(txtIdVentaU3.getText(), TablaCamp);
    }//GEN-LAST:event_txtIdVentaU3KeyReleased

    private void btnModificarCamp2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarCamp2ActionPerformed
        limpiarCamp();
        MostrarCampBD();
    }//GEN-LAST:event_btnModificarCamp2ActionPerformed

    private void btnModificarCamp1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarCamp1ActionPerformed
        // TODO add your handling code here:
        limpiarCamp();
        ModificarCamp();
        MostrarCampBD();

    }//GEN-LAST:event_btnModificarCamp1ActionPerformed

    private void txtIdVentaU4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdVentaU4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdVentaU4ActionPerformed

    private void txtIdVentaU4KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdVentaU4KeyReleased
        // TODO add your handling code here:
        filtro(txtIdVentaU4.getText(), TablaProducto1);
    }//GEN-LAST:event_txtIdVentaU4KeyReleased

    private void AgregarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarProductoActionPerformed
        limpiarTablaProducto1();
        AgregarProducto();
        MostrarProducto();
    }//GEN-LAST:event_AgregarProductoActionPerformed

    private void btnActualizarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarProductoActionPerformed
        limpiarTablaProducto1();
        ActualizarProducto();
        MostrarProducto();
    }//GEN-LAST:event_btnActualizarProductoActionPerformed

    private void btnActualizarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTablaActionPerformed
        limpiarVenta();
        actualizarTotalesVentas();
        MostrarVenta();
    }//GEN-LAST:event_btnActualizarTablaActionPerformed
    public void limpiarA() {
        modelo.setRowCount(0);
    }

    public void limpiarCamp() {
        modeloCamp.setRowCount(0);
    }

    public void limpiarTablaProducto1() {
        modeloProducto.setRowCount(0);
    }

    public void limpiarVenta() {
        modeloVenta.setRowCount(0);
    }

    public void InsertarCamp() {
        String idCamp = NoCamp.getText();
        String FechaInicio = comboBoxAnio1.getSelectedItem().toString() + "-"
                + comboBoxMes1.getSelectedItem().toString() + "-"
                + comboBoxDia1.getSelectedItem().toString();

        String FechaFin = comboBoxAnio2.getSelectedItem().toString() + "-"
                + comboBoxMes2.getSelectedItem().toString() + "-"
                + comboBoxDia2.getSelectedItem().toString();
        // Validar que todos los campos necesarios estén completos
        if (idCamp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos");
            return;
        }

        try {
            // Asegurarse de que la conexión a la base de datos esté abierta
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            // Insertar el nuevo asesor
            String sql = "INSERT INTO Campaña (numCampaña, FechaInicial, FechaFinal) VALUES (?, ?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, idCamp);
            pst.setString(2, FechaInicio);
            pst.setString(3, FechaFin);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Nueva campaña registrada con éxito.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public void MostrarCampBD() {
        String sql = "SELECT Campaña.numCampaña, Campaña.FechaInicial, Campaña.FechaFinal, COALESCE(SUM(Ventas.Total), 0) AS TotalGenerado "
                + "FROM Campaña "
                + "LEFT JOIN Ventas ON Ventas.numCampaña = Campaña.numCampaña "
                + "GROUP BY Campaña.numCampaña, Campaña.FechaInicial, Campaña.FechaFinal";

        conn = conexion.conectar();
        System.out.println(sql);

        String[] datos = new String[4]; // Ajustado a 4 columnas
        try {
            st = conn.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                modeloCamp.addRow(datos);
            }

            TablaCamp.setModel(modeloCamp);

        } catch (SQLException error) {
            System.out.println("Error en Mostrar Tabla: " + error);
        }
    }

    public void ModificarCamp() {
        String numCampaña = NoCamp.getText();
        String FechaInicio = comboBoxAnio1.getSelectedItem().toString() + "-"
                + comboBoxMes1.getSelectedItem().toString() + "-"
                + comboBoxDia1.getSelectedItem().toString();

        String FechaFin = comboBoxAnio2.getSelectedItem().toString() + "-"
                + comboBoxMes2.getSelectedItem().toString() + "-"
                + comboBoxDia2.getSelectedItem().toString();
        // Validar que todos los campos necesarios estén completos
        if (numCampaña.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos");
            return;
        }

        try {
            // Asegurarse de que la conexión a la base de datos esté abierta
            if (conn == null || conn.isClosed()) {
                conn = conexion.conectar();
            }

            // Modificar la campaña existente
            String sql = "UPDATE Campaña SET FechaInicial = ?, FechaFinal = ? WHERE numCampaña = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, FechaInicio);
            pst.setString(2, FechaFin);
            pst.setString(3, numCampaña);

            int filasAfectadas = pst.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(this, "Campaña modificada con éxito.");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la campaña con el número proporcionado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ActVenta;
    private javax.swing.JButton ActVenta1;
    private javax.swing.JButton AddVenta;
    private javax.swing.JButton AgregarProducto;
    private javax.swing.JCheckBox Azul;
    private javax.swing.JPanel Campana;
    private javax.swing.JCheckBox ChAgregar;
    private javax.swing.JPanel Cliente;
    private javax.swing.JTextField NoCamp;
    private javax.swing.JPanel Producto;
    private javax.swing.JTable TablaAsesor;
    private javax.swing.JTable TablaCamp;
    private javax.swing.JTable TablaProducto1;
    private javax.swing.JTable TablaVenta;
    private javax.swing.JCheckBox Tinto;
    private javax.swing.JPanel Venta;
    private javax.swing.JCheckBox Verde;
    private javax.swing.JButton btnActualizarProducto;
    private javax.swing.JButton btnActualizarTabla;
    private javax.swing.JButton btnAgregarCamp;
    private javax.swing.JButton btnModificarCamp1;
    private javax.swing.JButton btnModificarCamp2;
    private javax.swing.JComboBox<String> comboBoxAnio1;
    private javax.swing.JComboBox<String> comboBoxAnio2;
    private javax.swing.JComboBox<String> comboBoxDia1;
    private javax.swing.JComboBox<String> comboBoxDia2;
    private javax.swing.JComboBox<String> comboBoxMes1;
    private javax.swing.JComboBox<String> comboBoxMes2;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private PanelRound panelRound1;
    private PanelTabla.TabbedPaneCustom tabbedPaneCustom1;
    private javax.swing.JLabel txtAsesor;
    private javax.swing.JLabel txtCamp;
    private javax.swing.JTextField txtCampaña;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCodigoProducto;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtDescuento;
    private javax.swing.JTextField txtIdVentaU1;
    private javax.swing.JTextField txtIdVentaU2;
    private javax.swing.JTextField txtIdVentaU3;
    private javax.swing.JTextField txtIdVentaU4;
    private javax.swing.JTextField txtNoAsesor;
    private javax.swing.JTextField txtNoVenta;
    private javax.swing.JLabel txtNombre;
    private javax.swing.JLabel txtNombre1;
    private javax.swing.JLabel txtNombre2;
    private javax.swing.JTextField txtNombreA;
    private javax.swing.JTextField txtNumeroCliente;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
