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
public class formCitas extends javax.swing.JPanel {

    /**
     * Creates new form formCitas
     */
    public formCitas() {
            initComponents();

            citas_tb.setModel(new javax.swing.table.DefaultTableModel(
                    new Object [][] {},
                    new String [] { "ID", "Fecha", "Hora", "Cliente", "Servicio", "Estado", "Precio" }
                ));

            factura_bt.addActionListener(e -> imprimirFactura());
            AGREGAR_BT.addActionListener(e -> AGREGAR_BTActionPerformed(e));
            ACTUALIZAR_BT.addActionListener(e -> ACTUALIZAR_BTActionPerformed(e));
            ELIMINAR_BT.addActionListener(e -> ELIMINAR_BTActionPerformed(e));
            // Listener del precio UNA SOLA VEZ, aquí, no en llenarTodosLosCombos
            cmbServicio.addActionListener(e -> actualizarPrecio());
            cargarTabla();
            llenarTodosLosCombos();
            activarActualizacionAutomatica(); // <-- ESTO ES LO QUE FALTABA
            citas_tb.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) cargarDatosDesdeTabla();
                });
            aplicarEstilos();
        }
    
        private int getId(String texto) {
        if (texto == null) return 0;
        try { return Integer.parseInt(texto.split(" - ")[0].trim()); }
        catch (Exception e) { return 0; }
    }
        
      private int idCitaSeleccionada = -1;

    private void actualizarPrecio() {
        try {
            String sql = (String) cmbServicio.getSelectedItem();
            if (sql == null) return;
            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            PreparedStatement ps = cn.prepareStatement("SELECT precio FROM servicios WHERE id = ?");
            ps.setInt(1, getId(sql));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) txtprecio.setText(String.format("%,.0f", rs.getDouble("precio")));
            cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        
        
    }
    





    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        citas_tb = new javax.swing.JTable();
        cmbCliente = new javax.swing.JComboBox<>();
        cmbServicio = new javax.swing.JComboBox<>();
        cmbEmpleado = new javax.swing.JComboBox<>();
        cmbFecha = new javax.swing.JComboBox<>();
        cmdHora = new javax.swing.JComboBox<>();
        ACTUALIZAR_BT = new javax.swing.JButton();
        AGREGAR_BT = new javax.swing.JButton();
        ELIMINAR_BT = new javax.swing.JButton();
        cmdEstado = new javax.swing.JComboBox<>();
        txtprecio = new javax.swing.JTextField();
        txtnota = new javax.swing.JTextField();
        factura_bt = new javax.swing.JButton();

        setBackground(new java.awt.Color(0, 30, 60));
        setMinimumSize(new java.awt.Dimension(1250, 762));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        citas_tb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Hora", "Cliente", "Servicio", "Estado", "Precio"
            }
        ));
        jScrollPane1.setViewportView(citas_tb);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 1220, -1));

        cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>());
        add(cmbCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 62, 178, -1));

        cmbServicio.setModel(new javax.swing.DefaultComboBoxModel<>());
        add(cmbServicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(426, 62, 178, -1));

        cmbEmpleado.setModel(new javax.swing.DefaultComboBoxModel<>());
        add(cmbEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(839, 62, 178, -1));

        cmbFecha.setModel(new javax.swing.DefaultComboBoxModel<>());
        add(cmbFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 145, 178, -1));

        cmdHora.setModel(new javax.swing.DefaultComboBoxModel<>());
        add(cmdHora, new org.netbeans.lib.awtextra.AbsoluteConstraints(426, 145, 178, -1));

        ACTUALIZAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/actualizado.png"))); // NOI18N
        ACTUALIZAR_BT.setText("ACTUALIZAR");
        add(ACTUALIZAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 290, 180, 34));

        AGREGAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/agregar.png"))); // NOI18N
        AGREGAR_BT.setText("AGREGAR");
        add(AGREGAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 290, 150, 34));

        ELIMINAR_BT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/eliminar.png"))); // NOI18N
        ELIMINAR_BT.setText("ELIMINAR");
        add(ELIMINAR_BT, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 290, 140, 34));

        cmdEstado.setModel(new javax.swing.DefaultComboBoxModel<>());
        add(cmdEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 145, 180, -1));
        add(txtprecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 178, -1));
        add(txtnota, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 178, -1));

        factura_bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestor_citas/imagenes/ticket.png"))); // NOI18N
        factura_bt.setText("FACTURA");
        add(factura_bt, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 290, 150, 34));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ACTUALIZAR_BT;
    private javax.swing.JButton AGREGAR_BT;
    private javax.swing.JButton ELIMINAR_BT;
    private javax.swing.JTable citas_tb;
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JComboBox<String> cmbEmpleado;
    private javax.swing.JComboBox<String> cmbFecha;
    private javax.swing.JComboBox<String> cmbServicio;
    private javax.swing.JComboBox<String> cmdEstado;
    private javax.swing.JComboBox<String> cmdHora;
    private javax.swing.JButton factura_bt;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtnota;
    private javax.swing.JTextField txtprecio;
    // End of variables declaration//GEN-END:variables

    private void llenarTodosLosCombos() {
        
        try {
            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();

            cmbCliente.removeAllItems();
            ResultSet rsC = cn.prepareStatement("SELECT id, nombre FROM clientes ORDER BY nombre").executeQuery();
            while (rsC.next()) cmbCliente.addItem(rsC.getInt("id") + " - " + rsC.getString("nombre"));

            cmbServicio.removeAllItems();
            ResultSet rsS = cn.prepareStatement("SELECT id, nombre FROM servicios ORDER BY nombre").executeQuery();
            while (rsS.next()) cmbServicio.addItem(rsS.getInt("id") + " - " + rsS.getString("nombre"));

            cmbEmpleado.removeAllItems();
            cmbEmpleado.addItem("0 - Sin asignar");
            ResultSet rsE = cn.prepareStatement("SELECT id, nombre FROM empleados ORDER BY nombre").executeQuery();
            while (rsE.next()) cmbEmpleado.addItem(rsE.getInt("id") + " - " + rsE.getString("nombre"));

            cmbFecha.removeAllItems();
                java.time.LocalDate hoy = java.time.LocalDate.now();
                for (int i = 0; i < 365; i++) cmbFecha.addItem(hoy.plusDays(i).toString());

            cmdHora.removeAllItems();
            for (int h = 8; h <= 19; h++) {
                cmdHora.addItem(String.format("%02d:00", h));
                if (h != 19) cmdHora.addItem(String.format("%02d:30", h));
            }
            cmdHora.setSelectedItem("09:00");

            cmdEstado.removeAllItems();
            cmdEstado.addItem("PENDIENTE");
            cmdEstado.addItem("CONFIRMADA");
            cmdEstado.addItem("REALIZADA");
            cmdEstado.addItem("CANCELADA");

            cn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error llenando combos: " + e.getMessage());
        }
    
            

    }
    
    private void cargarComboServicios() {
    Object seleccionado = cmbServicio.getSelectedItem();
    cmbServicio.removeAllItems();
    try {
        coneccion bd = new coneccion();
        Connection cn = bd.iniciar();
        ResultSet rsS = cn.prepareStatement("SELECT id, nombre FROM servicios ORDER BY nombre").executeQuery();
        while (rsS.next()) cmbServicio.addItem(rsS.getInt("id") + " - " + rsS.getString("nombre"));
        cn.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    if (seleccionado != null) cmbServicio.setSelectedItem(seleccionado);
}

private void activarActualizacionAutomatica() {
    // 1. Cada vez que entras a la pestaña de Citas, recarga TODO
    this.addComponentListener(new java.awt.event.ComponentAdapter() {
        @Override
        public void componentShown(java.awt.event.ComponentEvent e) {
            llenarTodosLosCombos();
            cargarTabla();
        }
    });

    // 2. Cada vez que abres el combo de Servicios, lo recarga por si acaso
    cmbServicio.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
        @Override public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
            cargarComboServicios();
        }
        @Override public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}
        @Override public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
    });

    // 3. Lo mismo para Clientes y Empleados
    cmbCliente.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
        @Override public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
            llenarTodosLosCombos();
        }
        @Override public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}
        @Override public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
    });
}

    private void AGREGAR_BTActionPerformed(ActionEvent e) {
        try {
            if (cmbCliente.getSelectedItem() == null || cmbServicio.getSelectedItem() == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Elige cliente y servicio");
                return;
            }
            int idCliente = getId((String) cmbCliente.getSelectedItem());
            int idServicio = getId((String) cmbServicio.getSelectedItem());
            int idEmpleado = getId((String) cmbEmpleado.getSelectedItem());
            String fechaTexto = cmbFecha.getSelectedItem().toString().trim();
            String horaTexto = cmdHora.getSelectedItem().toString().trim();
            if (horaTexto.length() == 5) horaTexto += ":00";
            java.sql.Date fechaSQL = java.sql.Date.valueOf(fechaTexto);
            java.sql.Time horaSQL = java.sql.Time.valueOf(horaTexto);
            double precio = Double.parseDouble(txtprecio.getText().replace(",", "").replace(".", ""));
            String notas = txtnota.getText().trim();

            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            PreparedStatement ps = cn.prepareStatement(
                "INSERT INTO citas (id_cliente, id_servicio, id_empleado, fecha, hora, estado, precio, notas) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            ps.setInt(1, idCliente);
            ps.setInt(2, idServicio);
            if (idEmpleado == 0) ps.setNull(3, java.sql.Types.INTEGER);
            else ps.setInt(3, idEmpleado);
            ps.setDate(4, fechaSQL);
            ps.setTime(5, horaSQL);
            ps.setString(6, cmdEstado.getSelectedItem().toString());
            ps.setDouble(7, precio);
            ps.setString(8, notas.isEmpty() ? null : notas);
            ps.executeUpdate();
            cn.close();
            javax.swing.JOptionPane.showMessageDialog(this, "Cita guardada!");
            cargarTabla();
        } catch (Exception ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    

        private void ACTUALIZAR_BTActionPerformed(ActionEvent e) {
        if (idCitaSeleccionada == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Primero selecciona una cita en la tabla");
            return;
        }
        try {
            int idCliente = getId((String) cmbCliente.getSelectedItem());
            int idServicio = getId((String) cmbServicio.getSelectedItem());
            int idEmpleado = getId((String) cmbEmpleado.getSelectedItem());
            java.sql.Date fechaSQL = java.sql.Date.valueOf(cmbFecha.getSelectedItem().toString().trim());
            String horaTexto = cmdHora.getSelectedItem().toString().trim();
            if (horaTexto.length() == 5) horaTexto += ":00";
            double precio = Double.parseDouble(txtprecio.getText().replace(",", "").replace(".", ""));
            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            PreparedStatement ps = cn.prepareStatement(
                "UPDATE citas SET id_cliente=?, id_servicio=?, id_empleado=?, fecha=?, hora=?, estado=?, precio=?, notas=? WHERE id=?");
            ps.setInt(1, idCliente);
            ps.setInt(2, idServicio);
            if (idEmpleado == 0) ps.setNull(3, java.sql.Types.INTEGER); else ps.setInt(3, idEmpleado);
            ps.setDate(4, fechaSQL);
            ps.setTime(5, java.sql.Time.valueOf(horaTexto));
            ps.setString(6, cmdEstado.getSelectedItem().toString());
            ps.setDouble(7, precio);
            ps.setString(8, txtnota.getText().trim());
            ps.setInt(9, idCitaSeleccionada);
            ps.executeUpdate();
            cn.close();
            javax.swing.JOptionPane.showMessageDialog(this, "Cita modificada!");
            idCitaSeleccionada = -1;
            cargarTabla();
        } catch (Exception ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error al modificar: " + ex.getMessage());
        }
    }

    private void ELIMINAR_BTActionPerformed(ActionEvent e) {
        int fila = citas_tb.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Primero selecciona una cita en la tabla");
            return;
        }
        int confirmar = javax.swing.JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar esta cita?", "Eliminar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirmar != javax.swing.JOptionPane.YES_OPTION) return;
        try {
            int id = Integer.parseInt(citas_tb.getValueAt(fila, 0).toString());
            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM citas WHERE id = ?");
            ps.setInt(1, id);
            int borrados = ps.executeUpdate();
            cn.close();
            if (borrados > 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Cita eliminada!");
                idCitaSeleccionada = -1;
                cargarTabla();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "No se pudo eliminar");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
        }
    }

       private void cargarTabla() {
        try {
            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            DefaultTableModel modelo = (DefaultTableModel) citas_tb.getModel();
            modelo.setRowCount(0);
            ResultSet rs = cn.prepareStatement(
                "SELECT c.id, c.fecha, c.hora, cl.nombre as cliente, s.nombre as servicio, c.estado, c.precio " +
                "FROM citas c JOIN clientes cl ON c.id_cliente = cl.id " +
                "JOIN servicios s ON c.id_servicio = s.id ORDER BY c.fecha ASC, c.hora ASC").executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getDate("fecha").toString(),
                    rs.getTime("hora").toString().substring(0,5),
                    rs.getString("cliente"),
                    rs.getString("servicio"),
                    rs.getString("estado"),
                    String.format("%,.0f", rs.getDouble("precio"))
                });
            }
            cn.close();
            citas_tb.getColumnModel().getColumn(0).setMinWidth(0);
            citas_tb.getColumnModel().getColumn(0).setMaxWidth(0);
            citas_tb.getColumnModel().getColumn(0).setWidth(0);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void cargarDatosDesdeTabla() {
        int fila = citas_tb.getSelectedRow();
        if (fila == -1) return;
        try {
            idCitaSeleccionada = Integer.parseInt(citas_tb.getValueAt(fila, 0).toString());
            String cliente = citas_tb.getValueAt(fila, 3).toString();
            String servicio = citas_tb.getValueAt(fila, 4).toString();
            String estado = citas_tb.getValueAt(fila, 5).toString();
            txtprecio.setText(citas_tb.getValueAt(fila, 6).toString());

            for (int i = 0; i < cmbCliente.getItemCount(); i++) {
                if (cmbCliente.getItemAt(i).contains(cliente)) { cmbCliente.setSelectedIndex(i); break; }
            }
            for (int i = 0; i < cmbServicio.getItemCount(); i++) {
                if (cmbServicio.getItemAt(i).contains(servicio)) { cmbServicio.setSelectedIndex(i); break; }
            }
            cmdEstado.setSelectedItem(estado);

            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            PreparedStatement ps = cn.prepareStatement("SELECT fecha, hora, notas, id_empleado FROM citas WHERE id = ?");
            ps.setInt(1, idCitaSeleccionada);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cmbFecha.setSelectedItem(rs.getDate("fecha").toString());
                cmdHora.setSelectedItem(rs.getTime("hora").toString().substring(0,5));
                txtnota.setText(rs.getString("notas") == null ? "" : rs.getString("notas"));
                int idEmp = rs.getInt("id_empleado");
                for (int i = 0; i < cmbEmpleado.getItemCount(); i++) {
                    if (getId(cmbEmpleado.getItemAt(i)) == idEmp) { cmbEmpleado.setSelectedIndex(i); break; }
                }
            }
            cn.close();
        } catch (Exception ex) { ex.printStackTrace(); }
    }

        private void aplicarEstilos() {
        java.awt.Color NEGRO = new java.awt.Color(18, 18, 18);       // #121212
        java.awt.Color TARJETA = new java.awt.Color(28, 28, 28);     // #1C1C1C
        java.awt.Color DORADO = new java.awt.Color(201, 168, 106);   // #C9A86A
        java.awt.Color DORADO_CLARO = new java.awt.Color(232, 200, 116); // #E8C874
        java.awt.Color BLANCO = new java.awt.Color(255, 255, 255);
        java.awt.Color GRIS_DORADO = new java.awt.Color(184, 168, 138); // #B8A88A
        java.awt.Color BORDE = new java.awt.Color(138, 115, 64);     // #8A7340

        // Fondo del panel
        this.setBackground(NEGRO);

        // ========== TABLA ==========
        citas_tb.setBackground(TARJETA);
        citas_tb.setForeground(BLANCO);
        citas_tb.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        citas_tb.setRowHeight(32);
        citas_tb.setGridColor(new java.awt.Color(50, 42, 25));
        citas_tb.setShowGrid(true);
        citas_tb.setSelectionBackground(DORADO);
        citas_tb.setSelectionForeground(NEGRO);
        citas_tb.setFillsViewportHeight(true);
        jScrollPane1.getViewport().setBackground(TARJETA);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(BORDE, 1));

        // Encabezado de la tabla - dorado con letra negra
        javax.swing.table.JTableHeader header = citas_tb.getTableHeader();
        header.setBackground(DORADO);
        header.setForeground(NEGRO);
        header.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        header.setPreferredSize(new java.awt.Dimension(header.getWidth(), 36));
        header.setReorderingAllowed(false);
        // Para que el encabezado sí tome el color
        ((javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer())
            .setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        // Centrar Fecha y Hora y Precio
        javax.swing.table.DefaultTableCellRenderer centro = new javax.swing.table.DefaultTableCellRenderer();
        centro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        citas_tb.getColumnModel().getColumn(1).setCellRenderer(centro); // Fecha
        citas_tb.getColumnModel().getColumn(2).setCellRenderer(centro); // Hora
        citas_tb.getColumnModel().getColumn(6).setCellRenderer(centro); // Precio

        // ========== COMBOBOX ==========
        javax.swing.JComboBox[] combos = {cmbCliente, cmbServicio, cmbEmpleado, cmbFecha, cmdHora, cmdEstado};
        for (javax.swing.JComboBox cmb : combos) {
            cmb.setBackground(TARJETA);
            cmb.setForeground(BLANCO);
            cmb.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
            cmb.setBorder(javax.swing.BorderFactory.createLineBorder(BORDE, 1));
            // Color de la lista desplegable
            cmb.setRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override
                public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                    super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    if (isSelected) {
                        setBackground(DORADO);
                        setForeground(NEGRO);
                    } else {
                        setBackground(TARJETA);
                        setForeground(BLANCO);
                    }
                    setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8));
                    return this;
                }
            });
        }

        // ========== CAMPOS DE TEXTO ==========
        txtprecio.setBackground(TARJETA);
        txtprecio.setForeground(DORADO_CLARO);
        txtprecio.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        txtprecio.setCaretColor(BLANCO);
        txtprecio.setBorder(javax.swing.BorderFactory.createLineBorder(BORDE, 1));

        txtnota.setBackground(TARJETA);
        txtnota.setForeground(BLANCO);
        txtnota.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        txtnota.setCaretColor(BLANCO);
        txtnota.setBorder(javax.swing.BorderFactory.createLineBorder(BORDE, 1));

        // ========== BOTONES ==========
        AGREGAR_BT.setBackground(DORADO_CLARO);
        AGREGAR_BT.setForeground(NEGRO);
        AGREGAR_BT.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        AGREGAR_BT.setFocusPainted(false);
        AGREGAR_BT.setBorderPainted(false);

        ACTUALIZAR_BT.setBackground(DORADO);
        ACTUALIZAR_BT.setForeground(NEGRO);
        ACTUALIZAR_BT.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        ACTUALIZAR_BT.setFocusPainted(false);
        ACTUALIZAR_BT.setBorderPainted(false);

        ELIMINAR_BT.setBackground(new java.awt.Color(163, 58, 58));
        ELIMINAR_BT.setForeground(BLANCO);
        ELIMINAR_BT.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        ELIMINAR_BT.setFocusPainted(false);
        ELIMINAR_BT.setBorderPainted(false);
        
        factura_bt.setBackground(new java.awt.Color(212, 175, 55));
        factura_bt.setForeground(NEGRO);
        factura_bt.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        factura_bt.setFocusPainted(false);
        factura_bt.setBorderPainted(false);

        
                // ========== COLORES POR ESTADO ==========
        // Columna 5 = Estado
        citas_tb.getColumnModel().getColumn(5).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));

                if (isSelected) {
                    // Si la fila está seleccionada, que siga dorada
                    setBackground(DORADO);
                    setForeground(NEGRO);
                    return this;
                }

                String estado = value == null ? "" : value.toString().toUpperCase().trim();
                switch (estado) {
                    case "PENDIENTE":
                        setBackground(new java.awt.Color(80, 65, 20)); // dorado oscuro de fondo
                        setForeground(DORADO_CLARO); // letra dorado claro
                        break;
                    case "CONFIRMADA":
                        setBackground(new java.awt.Color(20, 70, 50)); // verde oscuro
                        setForeground(new java.awt.Color(120, 255, 180));
                        break;
                    case "REALIZADA":
                        setBackground(new java.awt.Color(28, 28, 28)); // negro
                        setForeground(BLANCO);
                        break;
                    case "CANCELADA":
                        setBackground(new java.awt.Color(90, 25, 25)); // rojo oscuro
                        setForeground(new java.awt.Color(255, 150, 150));
                        break;
                    default:
                        setBackground(TARJETA);
                        setForeground(BLANCO);
                        break;
                }
                return this;
            }
        });
    }

            private void imprimirFactura() {
        int fila = citas_tb.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Primero selecciona una cita en la tabla");
            return;
        }
        int idCita = Integer.parseInt(citas_tb.getValueAt(fila, 0).toString());
        try {
            coneccion bd = new coneccion();
            Connection cn = bd.iniciar();
            PreparedStatement ps = cn.prepareStatement(
                "SELECT c.id, c.fecha, c.hora, c.estado, c.precio, c.telefono, c.notas, " +
                "cl.nombre as cliente, s.nombre as servicio, e.nombre as empleado " +
                "FROM citas c " +
                "JOIN clientes cl ON c.id_cliente = cl.id " +
                "JOIN servicios s ON c.id_servicio = s.id " +
                "LEFT JOIN empleados e ON c.id_empleado = e.id " +
                "WHERE c.id = ?");
            ps.setInt(1, idCita);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) { cn.close(); return; }

            String cliente = rs.getString("cliente");
            String servicio = rs.getString("servicio");
            String empleado = rs.getString("empleado") == null ? "Sin asignar" : rs.getString("empleado");
            String fecha = rs.getDate("fecha").toString();
            String hora = rs.getTime("hora").toString().substring(0, 5);
            String estado = rs.getString("estado");
            double precio = rs.getDouble("precio");
            String telefono = rs.getString("telefono") == null ? "" : rs.getString("telefono");
            String notas = rs.getString("notas") == null ? "" : rs.getString("notas");
            cn.close();

            String html = "<html><body style='font-family:Segoe UI; padding:20px; color:#111;'>"
                + "<div style='text-align:center; border-bottom:3px solid #D4AF37; padding-bottom:10px;'>"
                + "<h1 style='margin:0; font-size:28px;'>NEXYRA <span style='color:#D4AF37;'>STUDIO</span></h1>"
                + "<p style='margin:2px;'>Barberia & Estetica | Monteria, Cordoba</p>"
                + "<p style='margin:2px;'>Tel: 310 123 4567</p>"
                + "</div>"
                + "<h2 style='text-align:center;'>FACTURA # " + String.format("%04d", idCita) + "</h2>"
                + "<table style='width:100%; font-size:14px;'>"
                + "<tr><td><b>Cliente:</b></td><td>" + cliente + "</td></tr>"
                + "<tr><td><b>Telefono:</b></td><td>" + telefono + "</td></tr>"
                + "<tr><td><b>Fecha:</b></td><td>" + fecha + "</td></tr>"
                + "<tr><td><b>Hora:</b></td><td>" + hora + "</td></tr>"
                + "<tr><td><b>Empleado:</b></td><td>" + empleado + "</td></tr>"
                + "<tr><td><b>Estado:</b></td><td>" + estado + "</td></tr>"
                + "</table><br>"
                + "<table style='width:100%; border-collapse:collapse; font-size:14px;'>"
                + "<tr style='background:#111; color:#D4AF37;'><th style='padding:8px; text-align:left;'>SERVICIO</th><th style='padding:8px; text-align:right;'>PRECIO</th></tr>"
                + "<tr><td style='padding:8px; border-bottom:1px solid #ccc;'>" + servicio + "</td><td style='padding:8px; border-bottom:1px solid #ccc; text-align:right;'>$ " + String.format("%,.0f", precio) + "</td></tr>"
                + "</table>"
                + "<h3 style='text-align:right;'>TOTAL: $ " + String.format("%,.0f", precio) + "</h3>"
                + (notas.isEmpty() ? "" : "<p><b>Notas:</b> " + notas + "</p>")
                + "<p style='text-align:center; margin-top:30px; border-top:1px solid #ccc; padding-top:10px;'>Gracias por elegir Nexyra Studio! Te esperamos de nuevo.</p>"
                + "</body></html>";

            javax.swing.JEditorPane editor = new javax.swing.JEditorPane("text/html", html);
            editor.setEditable(false);

            // ===== LAS 2 OPCIONES QUE QUIERES =====
            Object[] opciones = {"IMPRIMIR", "DESCARGAR", "CANCELAR"};
            int opcion = javax.swing.JOptionPane.showOptionDialog(this,
                new javax.swing.JScrollPane(editor),
                "Factura #" + String.format("%04d", idCita) + " - " + cliente,
                javax.swing.JOptionPane.YES_NO_CANCEL_OPTION,
                javax.swing.JOptionPane.PLAIN_MESSAGE,
                null, opciones, opciones[0]);

            if (opcion == 0) {
                // IMPRIMIR: solo abre la ventana de imprimir, tú eliges impresora o Guardar como PDF
                editor.print();
                javax.swing.JOptionPane.showMessageDialog(this, "Factura enviada a impresión.");
            } else if (opcion == 1) {
                // DESCARGAR: guarda el archivo
                javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
                chooser.setDialogTitle("Guardar factura");
                chooser.setSelectedFile(new java.io.File("Factura_Nexyra_" + String.format("%04d", idCita) + "_" + cliente.replace(" ", "_") + ".html"));
                int guardar = chooser.showSaveDialog(this);
                if (guardar == javax.swing.JFileChooser.APPROVE_OPTION) {
                    java.io.File archivo = chooser.getSelectedFile();
                    if (!archivo.getName().toLowerCase().endsWith(".html")) {
                        archivo = new java.io.File(archivo.getAbsolutePath() + ".html");
                    }
                    java.nio.file.Files.write(archivo.toPath(), html.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                    javax.swing.JOptionPane.showMessageDialog(this, "Factura descargada en:\n" + archivo.getAbsolutePath());

                    // ESTO ERA LO QUE TE DABA ERROR, AHORA YA ESTÁ ARREGLADO PARA LINUX
                    try {
                        if (java.awt.Desktop.isDesktopSupported() && java.awt.Desktop.getDesktop().isSupported(java.awt.Desktop.Action.BROWSE)) {
                            java.awt.Desktop.getDesktop().browse(archivo.toURI());
                        } else {
                            Runtime.getRuntime().exec(new String[]{"xdg-open", archivo.getAbsolutePath()});
                        }
                    } catch (Exception ex2) {
                        // Si no se puede abrir solo, no importa, el archivo ya quedó guardado
                        System.out.println("Ya quedó guardada en: " + archivo.getAbsolutePath());
                    }
                }
            }
            // CANCELAR no hace nada

        } catch (Exception ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}