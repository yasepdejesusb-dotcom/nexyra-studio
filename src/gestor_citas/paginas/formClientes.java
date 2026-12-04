/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gestor_citas.paginas;
import gestor_citas.coneccion.coneccion;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.SQLDataException;
import java.sql.*;
import java.sql.DriverManager;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author yasepbrinez
 */
public class formClientes extends javax.swing.JPanel {

    public formClientes() throws SQLException {
        initComponents();
        aplicarEstilos();
        actualizarTB();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
   

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contendor_clientes = new javax.swing.JPanel();
        nombre_txt = new javax.swing.JTextField();
        correo_txt = new javax.swing.JTextField();
        telefono_txt = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        clientes_tb = new javax.swing.JTable();
        AGREGAR_BT = new javax.swing.JButton();
        ELIMINAR_BT = new javax.swing.JButton();
        MODIFICAR_BT = new javax.swing.JButton();
        EXPORTAR_BT = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setMinimumSize(new java.awt.Dimension(1250, 762));
        setPreferredSize(new java.awt.Dimension(1250, 762));
        setLayout(new java.awt.BorderLayout());

        contendor_clientes.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        contendor_clientes.add(nombre_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, 220, -1));
        contendor_clientes.add(correo_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 210, 220, -1));
        contendor_clientes.add(telefono_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 120, 220, -1));

        clientes_tb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "NOMBRE", "TELEFONO", "CORREO", "FECHA CREACION"
            }
        ));
        clientes_tb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                clientes_tbMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(clientes_tb);

        contendor_clientes.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 1200, -1));

        AGREGAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/agregar.png"))); // NOI18N
        AGREGAR_BT.setText("AGREGAR");
        AGREGAR_BT.addActionListener(this::AGREGAR_BTActionPerformed);
        contendor_clientes.add(AGREGAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 270, 140, -1));

        ELIMINAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/eliminar.png"))); // NOI18N
        ELIMINAR_BT.setText("ELIMINAR");
        ELIMINAR_BT.addActionListener(this::ELIMINAR_BTActionPerformed);
        contendor_clientes.add(ELIMINAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 270, 140, -1));

        MODIFICAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/modificar.png"))); // NOI18N
        MODIFICAR_BT.setText("MODIFICAR");
        MODIFICAR_BT.addActionListener(this::MODIFICAR_BTActionPerformed);
        contendor_clientes.add(MODIFICAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 270, -1, -1));

        EXPORTAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/save.png"))); // NOI18N
        EXPORTAR_BT.setText("EXPORTAR");
        EXPORTAR_BT.addActionListener(this::EXPORTAR_BTActionPerformed);
        contendor_clientes.add(EXPORTAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 270, 160, -1));

        jLabel1.setText("NOMBRE");
        contendor_clientes.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 90, -1, -1));

        jLabel2.setText("TELEFONO");
        contendor_clientes.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 90, -1, -1));

        jLabel3.setText("CORREO");
        contendor_clientes.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, -1, -1));

        add(contendor_clientes, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void ELIMINAR_BTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ELIMINAR_BTActionPerformed
        eliminarBT();
    }//GEN-LAST:event_ELIMINAR_BTActionPerformed

    private void AGREGAR_BTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AGREGAR_BTActionPerformed
        try {
            agregarBT();
        } catch (SQLException ex) {
            System.getLogger(formClientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_AGREGAR_BTActionPerformed

    private void MODIFICAR_BTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MODIFICAR_BTActionPerformed
        modificarBT();
    }//GEN-LAST:event_MODIFICAR_BTActionPerformed

    private void clientes_tbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientes_tbMouseClicked
       int fila = clientes_tb.getSelectedRow();
    if (fila != -1) {
        nombre_txt.setText(clientes_tb.getValueAt(fila, 1).toString());
        telefono_txt.setText(clientes_tb.getValueAt(fila, 2) != null ? clientes_tb.getValueAt(fila, 2).toString() : "");
        correo_txt.setText(clientes_tb.getValueAt(fila, 3) != null ? clientes_tb.getValueAt(fila, 3).toString() : "");
        // Para que no se vean grises como placeholder
        nombre_txt.setForeground(new java.awt.Color(240, 244, 255));
        telefono_txt.setForeground(new java.awt.Color(240, 244, 255));
        correo_txt.setForeground(new java.awt.Color(240, 244, 255));
    }

    }//GEN-LAST:event_clientes_tbMouseClicked

    private void EXPORTAR_BTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EXPORTAR_BTActionPerformed
        exportarBT();
    }//GEN-LAST:event_EXPORTAR_BTActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AGREGAR_BT;
    private javax.swing.JButton ELIMINAR_BT;
    private javax.swing.JButton EXPORTAR_BT;
    private javax.swing.JButton MODIFICAR_BT;
    private javax.swing.JTable clientes_tb;
    private javax.swing.JPanel contendor_clientes;
    private javax.swing.JTextField correo_txt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField nombre_txt;
    private javax.swing.JTextField telefono_txt;
    // End of variables declaration//GEN-END:variables

   
    private void aplicarEstilos() {
    estilizarPanel();
    estilizarTextFields();
    estilizarTabla();
    estilizarBotones();
}

// ============ 1. PANEL ============
private void estilizarPanel() {
    java.awt.Color FONDO = new java.awt.Color(10, 15, 30);
    contendor_clientes.setBackground(FONDO);
    this.setBackground(FONDO);

    java.awt.Font fontLabel = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12);
    java.awt.Color CYAN = new java.awt.Color(0, 229, 255);
    javax.swing.JLabel[] labels = {jLabel1, jLabel2, jLabel3};
    for (javax.swing.JLabel lbl : labels) {
        lbl.setFont(fontLabel);
        lbl.setForeground(CYAN);
    }
}

// ============ 2. TEXTFIELDS ============
private void estilizarTextFields() {
    estilizarUnTextField(nombre_txt, "Nombre del cliente");
    estilizarUnTextField(correo_txt, "correo@ejemplo.com");
    estilizarUnTextField(telefono_txt, "300 123 4567");
}

private void estilizarUnTextField(javax.swing.JTextField txt, String placeholder) {
    java.awt.Color FONDO_INPUT = new java.awt.Color(22, 32, 60);
    java.awt.Color BORDE_NORMAL = new java.awt.Color(55, 75, 130);
    java.awt.Color BORDE_FOCUS = new java.awt.Color(0, 229, 255);
    java.awt.Color TEXTO = new java.awt.Color(240, 244, 255);
    java.awt.Color PLACEHOLDER = new java.awt.Color(130, 145, 180);

    txt.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
    txt.setBackground(FONDO_INPUT);
    txt.setCaretColor(BORDE_FOCUS);
    txt.setBorder(javax.swing.BorderFactory.createCompoundBorder(
        new BordeNeon(BORDE_NORMAL, 16, 1.5f),
        javax.swing.BorderFactory.createEmptyBorder(10, 16, 10, 16)
    ));

    if (txt.getText().isEmpty()) {
        txt.setText(placeholder);
        txt.setForeground(PLACEHOLDER);
    }
    txt.addFocusListener(new java.awt.event.FocusAdapter() {
        @Override public void focusGained(java.awt.event.FocusEvent e) {
            if (txt.getText().equals(placeholder)) {
                txt.setText("");
                txt.setForeground(TEXTO);
            }
            txt.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                new BordeNeon(BORDE_FOCUS, 16, 2.2f),
                javax.swing.BorderFactory.createEmptyBorder(10, 16, 10, 16)
            ));
        }
        @Override public void focusLost(java.awt.event.FocusEvent e) {
            if (txt.getText().isEmpty()) {
                txt.setText(placeholder);
                txt.setForeground(PLACEHOLDER);
            }
            txt.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                new BordeNeon(BORDE_NORMAL, 16, 1.5f),
                javax.swing.BorderFactory.createEmptyBorder(10, 16, 10, 16)
            ));
        }
    });
}

// ============ 3. TABLA ============
private void estilizarTabla() {
    java.awt.Color FONDO_TABLA = new java.awt.Color(17, 25, 48);
    java.awt.Color FILA_PAR = new java.awt.Color(17, 25, 48);
    java.awt.Color FILA_IMPAR = new java.awt.Color(22, 32, 60);
    java.awt.Color TEXTO = new java.awt.Color(226, 232, 240);
    java.awt.Color SELECCION = new java.awt.Color(124, 77, 255);
    java.awt.Color BORDE = new java.awt.Color(55, 75, 130);

    clientes_tb.setBackground(FONDO_TABLA);
    clientes_tb.setForeground(TEXTO);
    clientes_tb.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
    clientes_tb.setRowHeight(44);
    clientes_tb.setShowVerticalLines(false);
    clientes_tb.setShowHorizontalLines(false);
    clientes_tb.setSelectionBackground(SELECCION);
    clientes_tb.setSelectionForeground(java.awt.Color.WHITE);
    clientes_tb.setIntercellSpacing(new java.awt.Dimension(0, 0));
    clientes_tb.setFillsViewportHeight(true);

    clientes_tb.getTableHeader().setDefaultRenderer(new HeaderElectrico());
    clientes_tb.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 46));
    clientes_tb.getTableHeader().setReorderingAllowed(false);

    jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(BORDE, 1));
    jScrollPane1.getViewport().setBackground(FONDO_TABLA);

    clientes_tb.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? FILA_PAR : FILA_IMPAR);
                c.setForeground(TEXTO);
            }
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 12));
            return c;
        }
    });
}

// ============ 4. BOTONES ============
private void estilizarBotones() {
    estilizarUnBoton(AGREGAR_BT, new java.awt.Color(0, 230, 118), new java.awt.Color(0, 180, 90), java.awt.Color.WHITE);
    estilizarUnBoton(EXPORTAR_BT, new java.awt.Color(0, 170, 255), new java.awt.Color(0, 120, 220), java.awt.Color.WHITE);
    estilizarUnBoton(MODIFICAR_BT, new java.awt.Color(255, 180, 0), new java.awt.Color(230, 130, 0), new java.awt.Color(20, 20, 20));
    estilizarUnBoton(ELIMINAR_BT, new java.awt.Color(255, 45, 85), new java.awt.Color(200, 20, 60), java.awt.Color.WHITE);
}

private void estilizarUnBoton(javax.swing.JButton btn, java.awt.Color color1, java.awt.Color color2, java.awt.Color colorTexto) {
    btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
    btn.setForeground(colorTexto);
    btn.setFocusPainted(false);
    btn.setBorderPainted(false);
    btn.setContentAreaFilled(false);
    btn.setOpaque(false);
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn.setUI(new BotonElectricoUI(color1, color2));
}

    private void actualizarTB() throws SQLException {
    coneccion bd = new coneccion();
    Connection cn = bd.iniciar();

    String sql = "SELECT id, nombre, telefono, correo, fecha_registro FROM clientes ORDER BY id ASC";

    java.sql.PreparedStatement ps = cn.prepareStatement(sql);
    java.sql.ResultSet rs = ps.executeQuery();

    javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) clientes_tb.getModel();
    modelo.setRowCount(0); // Limpia la tabla

    while (rs.next()) {
        Object[] fila = new Object[5];
        fila[0] = rs.getInt("id");
        fila[1] = rs.getString("nombre");
        fila[2] = rs.getString("telefono");
        fila[3] = rs.getString("correo");
        fila[4] = rs.getDate("fecha_registro");
        modelo.addRow(fila);
    }

    rs.close();
    ps.close();
    cn.close();
}

    private void agregarBT() throws SQLException {
    coneccion bd = new coneccion();
    Connection cn = bd.iniciar();

    // Sacamos los textos y quitamos los placeholders
    String nombre = nombre_txt.getText().trim();
    String telefono = telefono_txt.getText().trim();
    String correo = correo_txt.getText().trim();

    if (nombre.equals("Nombre del cliente")) nombre = "";
    if (telefono.equals("300 123 4567")) telefono = "";
    if (correo.equals("correo@ejemplo.com")) correo = "";

    // Validación - nombre es obligatorio
    if (nombre.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "El nombre es obligatorio");
        nombre_txt.requestFocus();
        cn.close();
        return;
    }

    try {
        String sql = "INSERT INTO clientes (nombre, telefono, correo) VALUES (?, ?, ?)";
        java.sql.PreparedStatement ps = cn.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setString(2, telefono);
        ps.setString(3, correo);
        ps.executeUpdate();
        ps.close();

        javax.swing.JOptionPane.showMessageDialog(this, "Cliente agregado correctamente");
        
        // Limpiar campos
        nombre_txt.setText("");
        telefono_txt.setText("");
        correo_txt.setText("");
        nombre_txt.requestFocus();

        // Recargar la tabla para que aparezca de una vez
        actualizarTB();

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al agregar: " + e.getMessage());
    } finally {
        cn.close();
    }
}

    private void eliminarBT() {
    int fila = clientes_tb.getSelectedRow();

    // 1. Si no seleccionó nada
    if (fila == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Primero selecciona un cliente en la tabla");
        return;
    }

    // 2. Sacamos el ID y el nombre de la fila seleccionada
    int id = (int) clientes_tb.getValueAt(fila, 0);
    String nombre = clientes_tb.getValueAt(fila, 1).toString();

    // 3. Confirmar
    int confirmar = javax.swing.JOptionPane.showConfirmDialog(this,
            "¿Seguro que quieres eliminar a " + nombre + "?",
            "Eliminar cliente",
            javax.swing.JOptionPane.YES_NO_OPTION);

    if (confirmar != javax.swing.JOptionPane.YES_OPTION) {
        return;
    }

    // 4. Eliminar en la BD
    try {
        coneccion bd = new coneccion();
        Connection cn = bd.iniciar();

        String sql = "DELETE FROM clientes WHERE id = ?";
        java.sql.PreparedStatement ps = cn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        cn.close();

        javax.swing.JOptionPane.showMessageDialog(this, "Cliente eliminado");
        actualizarTB();

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
    }
}

    private void modificarBT() {
    int fila = clientes_tb.getSelectedRow();

    
    if (fila == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Primero selecciona un cliente en la tabla");
        return;
    }

    
    int id = (int) clientes_tb.getValueAt(fila, 0);

    
    String nombre = nombre_txt.getText().trim();
    String telefono = telefono_txt.getText().trim();
    String correo = correo_txt.getText().trim();

    
    if (nombre.equals("Nombre del cliente")) nombre = "";
    if (telefono.equals("300 123 4567")) telefono = "";
    if (correo.equals("correo@ejemplo.com")) correo = "";

    if (nombre.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío");
        return;
    }

    
    try {
        coneccion bd = new coneccion();
        Connection cn = bd.iniciar();

        String sql = "UPDATE clientes SET nombre = ?, telefono = ?, correo = ? WHERE id = ?";
        java.sql.PreparedStatement ps = cn.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setString(2, telefono);
        ps.setString(3, correo);
        ps.setInt(4, id);
        ps.executeUpdate();

        ps.close();
        cn.close();

        javax.swing.JOptionPane.showMessageDialog(this, "Cliente modificado correctamente");
        actualizarTB();

        // Limpiar
        nombre_txt.setText("");
        telefono_txt.setText("");
        correo_txt.setText("");

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al modificar: " + e.getMessage());
    }
}

    private void exportarBT() {
    // 1. Si la tabla está vacía
    if (clientes_tb.getRowCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "No hay clientes para exportar");
        return;
    }

    // 2. Ventana para elegir donde guardar
    javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
    fileChooser.setDialogTitle("Guardar clientes");
    fileChooser.setSelectedFile(new java.io.File("clientes.csv"));

    int opcion = fileChooser.showSaveDialog(this);
    if (opcion != javax.swing.JFileChooser.APPROVE_OPTION) {
        return;
    }

    java.io.File archivo = fileChooser.getSelectedFile();
    // Si no termina en .csv, se lo agregamos
    if (!archivo.getName().toLowerCase().endsWith(".csv")) {
        archivo = new java.io.File(archivo.getAbsolutePath() + ".csv");
    }

    // 3. Escribir el archivo
    try {
        java.io.FileWriter fw = new java.io.FileWriter(archivo);
        java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);

        // BOM para que Excel lea bien los acentos y la ñ
        bw.write("\uFEFF");
        // Encabezados
        bw.write("ID;NOMBRE;TELEFONO;CORREO;FECHA_REGISTRO");
        bw.newLine();

        // Filas
        for (int i = 0; i < clientes_tb.getRowCount(); i++) {
            String id = clientes_tb.getValueAt(i, 0) != null ? clientes_tb.getValueAt(i, 0).toString() : "";
            String nombre = clientes_tb.getValueAt(i, 1) != null ? clientes_tb.getValueAt(i, 1).toString() : "";
            String telefono = clientes_tb.getValueAt(i, 2) != null ? clientes_tb.getValueAt(i, 2).toString() : "";
            String correo = clientes_tb.getValueAt(i, 3) != null ? clientes_tb.getValueAt(i, 3).toString() : "";
            String fecha = clientes_tb.getValueAt(i, 4) != null ? clientes_tb.getValueAt(i, 4).toString() : "";

            bw.write(id + ";" + nombre + ";" + telefono + ";" + correo + ";" + fecha);
            bw.newLine();
        }

        bw.close();
        fw.close();

        javax.swing.JOptionPane.showMessageDialog(this, "Exportado correctamente en:\n" + archivo.getAbsolutePath());

        // Abrir el archivo automáticamente
        java.awt.Desktop.getDesktop().open(archivo);

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al exportar: " + e.getMessage());
    }
}
// ============ CLASES DE AYUDA ============
static class BordeNeon extends javax.swing.border.AbstractBorder {
    private final java.awt.Color color; private final int radio; private final float grosor;
    BordeNeon(java.awt.Color color, int radio, float grosor) { this.color = color; this.radio = radio; this.grosor = grosor; }
    @Override public void paintBorder(java.awt.Component c, java.awt.Graphics g, int x, int y, int w, int h) {
        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new java.awt.Color(color.getRed(), color.getGreen(), color.getBlue(), 40));
        g2.fillRoundRect(x + 1, y + 3, w - 2, h - 2, radio, radio);
        g2.setColor(color);
        g2.setStroke(new java.awt.BasicStroke(grosor));
        g2.drawRoundRect(x, y, w - 1, h - 1, radio, radio);
        g2.dispose();
    }
    @Override public java.awt.Insets getBorderInsets(java.awt.Component c) { return new java.awt.Insets(4, 8, 4, 8); }
}

static class HeaderElectrico extends javax.swing.table.DefaultTableCellRenderer {
    @Override
    public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        setBackground(new java.awt.Color(0, 229, 255));
        setForeground(new java.awt.Color(10, 15, 30));
        setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
        return this;
    }
}

static class BotonElectricoUI extends javax.swing.plaf.basic.BasicButtonUI {
    private final java.awt.Color c1, c2;
    BotonElectricoUI(java.awt.Color c1, java.awt.Color c2) { this.c1 = c1; this.c2 = c2; }
    @Override public void paint(java.awt.Graphics g, javax.swing.JComponent c) {
        javax.swing.JButton b = (javax.swing.JButton) c;
        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new java.awt.Color(0, 0, 0, 70));
        g2.fillRoundRect(2, 5, b.getWidth() - 4, b.getHeight() - 4, 20, 20);
        java.awt.GradientPaint grad = new java.awt.GradientPaint(0, 0, b.getModel().isPressed() ? c2.darker() : c1, 0, b.getHeight(), b.getModel().isRollover() ? c1.brighter() : c2);
        g2.setPaint(grad);
        g2.fillRoundRect(0, 0, b.getWidth() - 2, b.getHeight() - 4, 20, 20);
        g2.dispose();
        super.paint(g, c);
    }
}
}