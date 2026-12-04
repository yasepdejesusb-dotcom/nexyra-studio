/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gestor_citas.paginas;
import gestor_citas.coneccion.coneccion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class formUsuarios extends javax.swing.JPanel {

    private javax.swing.JTable usuarios_tb;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField usuario_txt;
    private javax.swing.JPasswordField contrasena_txt;
    private javax.swing.JComboBox<String> rol_cb;
    private javax.swing.JTextField buscador_txt;
    private javax.swing.JButton agregar_bt;
    private javax.swing.JButton actualizar_bt;
    private javax.swing.JButton eliminar_bt;
    private javax.swing.JButton exportar_bt;
    private javax.swing.table.TableRowSorter<javax.swing.table.TableModel> sorterUsuarios;

    public formUsuarios() {
        initComponents();
        construirUI();
        estilizarTodo();
        cargarRoles();
        cargarTabla();
        buscador();
        agregarPlaceholder();
        configurarClickTabla();
    }

    // ================= CONSTRUIR UI - ESTILO CLIENTES =================
    private void construirUI() {
        java.awt.Color FONDO_PANEL = new java.awt.Color(14, 22, 42);

        this.removeAll();
        this.setLayout(new java.awt.BorderLayout());
        this.setBackground(new java.awt.Color(10, 10, 10));
        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new java.awt.BorderLayout(0, 0));
        panel.setBackground(FONDO_PANEL);
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 35, 25, 35));

        javax.swing.JPanel top = new javax.swing.JPanel();
        top.setLayout(new javax.swing.BoxLayout(top, javax.swing.BoxLayout.Y_AXIS));
        top.setOpaque(false);

        usuario_txt = new javax.swing.JTextField();
        contrasena_txt = new javax.swing.JPasswordField();
        javax.swing.JPanel fila1 = new javax.swing.JPanel(new java.awt.GridLayout(2, 2, 30, 6));
        fila1.setOpaque(false);
        fila1.add(crearLabelCyan("USUARIO"));
        fila1.add(crearLabelCyan("CONTRASEÑA"));
        fila1.add(usuario_txt);
        fila1.add(contrasena_txt);
        top.add(fila1);
        top.add(javax.swing.Box.createVerticalStrut(14));

        rol_cb = new javax.swing.JComboBox<>();
        buscador_txt = new javax.swing.JTextField();
        javax.swing.JPanel fila2 = new javax.swing.JPanel(new java.awt.GridLayout(2, 2, 30, 6));
        fila2.setOpaque(false);
        fila2.add(crearLabelCyan("ROL"));
        fila2.add(crearLabelCyan("BUSCAR USUARIO"));
        fila2.add(rol_cb);
        fila2.add(buscador_txt);
        top.add(fila2);
        top.add(javax.swing.Box.createVerticalStrut(18));

        agregar_bt = new javax.swing.JButton("➕  AGREGAR");
        actualizar_bt = new javax.swing.JButton("✏️  MODIFICAR");
        eliminar_bt = new javax.swing.JButton("🗑️  ELIMINAR");
        exportar_bt = new javax.swing.JButton("📤  EXPORTAR");
        javax.swing.JPanel filaBotones = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 0));
        filaBotones.setOpaque(false);
        filaBotones.add(exportar_bt);
        filaBotones.add(actualizar_bt);
        filaBotones.add(eliminar_bt);
        filaBotones.add(agregar_bt);
        top.add(filaBotones);
        top.add(javax.swing.Box.createVerticalStrut(16));

        panel.add(top, java.awt.BorderLayout.NORTH);

        usuarios_tb = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane(usuarios_tb);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(900, 400));
        panel.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        this.add(panel, java.awt.BorderLayout.CENTER);

        agregar_bt.addActionListener(e -> agregarBT());
        actualizar_bt.addActionListener(e -> actualizarBT());
        eliminar_bt.addActionListener(e -> eliminarBT());
        exportar_bt.addActionListener(e -> exportarBT());

        this.revalidate();
        this.repaint();
    }

    private javax.swing.JLabel crearLabelCyan(String texto) {
        javax.swing.JLabel lbl = new javax.swing.JLabel(texto);
        lbl.setForeground(new java.awt.Color(0, 229, 255));
        lbl.setFont(new java.awt.Font("Segoe UI", 1, 11));
        return lbl;
    }

    private void estilizarTodo() {
        java.awt.Color FONDO_TXT = new java.awt.Color(18, 30, 58);
        java.awt.Color BLANCO = new java.awt.Color(220, 230, 245);
        java.awt.Color CYAN = new java.awt.Color(0, 229, 255);
        java.awt.Color FONDO = new java.awt.Color(14, 22, 42);
        java.awt.Color FONDO2 = new java.awt.Color(18, 28, 52);

        for (javax.swing.JTextField txt : new javax.swing.JTextField[]{usuario_txt, contrasena_txt, buscador_txt}) {
            txt.setBackground(FONDO_TXT);
            txt.setForeground(BLANCO);
            txt.setCaretColor(CYAN);
            txt.setFont(new java.awt.Font("Segoe UI", 0, 13));
            txt.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(35, 55, 95), 1),
                javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12)));
            txt.setOpaque(true);
            txt.setPreferredSize(new java.awt.Dimension(280, 38));
        }

        // Combo Rol
        rol_cb.setBackground(FONDO_TXT);
        rol_cb.setForeground(BLANCO);
        rol_cb.setFont(new java.awt.Font("Segoe UI", 0, 13));
        rol_cb.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(35, 55, 95), 1));
        rol_cb.setPreferredSize(new java.awt.Dimension(280, 38));
        rol_cb.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(isSelected ? CYAN : FONDO_TXT);
                setForeground(isSelected ? new java.awt.Color(10, 10, 10) : BLANCO);
                setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
                return this;
            }
        });

        estiloBotonPastilla(exportar_bt, new java.awt.Color(59, 130, 246));
        estiloBotonPastilla(actualizar_bt, new java.awt.Color(245, 158, 11));
        estiloBotonPastilla(eliminar_bt, new java.awt.Color(239, 68, 68));
        estiloBotonPastilla(agregar_bt, new java.awt.Color(34, 197, 94));

        usuarios_tb.setRowHeight(36);
        usuarios_tb.setShowGrid(false);
        usuarios_tb.setBackground(FONDO);
        usuarios_tb.setForeground(BLANCO);
        usuarios_tb.setFont(new java.awt.Font("Segoe UI", 0, 13));
        usuarios_tb.setSelectionBackground(CYAN);
        usuarios_tb.setSelectionForeground(new java.awt.Color(10, 10, 10));
        usuarios_tb.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.table.JTableHeader header = usuarios_tb.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new java.awt.Dimension(0, 38));
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                javax.swing.JLabel lbl = new javax.swing.JLabel(value != null ? value.toString() : "", javax.swing.SwingConstants.CENTER);
                lbl.setOpaque(true);
                lbl.setBackground(CYAN);
                lbl.setForeground(new java.awt.Color(10, 10, 10));
                lbl.setFont(new java.awt.Font("Segoe UI", 1, 12));
                return lbl;
            }
        });

        usuarios_tb.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                c.setFont(new java.awt.Font("Segoe UI", 0, 13));
                if (isSelected) {
                    c.setBackground(CYAN);
                    c.setForeground(new java.awt.Color(10, 10, 10));
                } else {
                    c.setBackground(row % 2 == 0 ? FONDO : FONDO2);
                    c.setForeground(BLANCO);
                    if (column == 3) c.setForeground(new java.awt.Color(140, 140, 150));
                }
                setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });

        jScrollPane1.getViewport().setBackground(FONDO);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(35, 55, 95), 1));
    }

    private void estiloBotonPastilla(javax.swing.JButton btn, java.awt.Color fondo) {
        btn.setForeground(java.awt.Color.WHITE);
        btn.setBackground(fondo);
        btn.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setPreferredSize(new java.awt.Dimension(165, 34));
        btn.setMinimumSize(new java.awt.Dimension(165, 34));
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 14, 8, 14));
    }

    private int getIdRol() {
        if (rol_cb.getSelectedItem() == null) return 1;
        try { return Integer.parseInt(rol_cb.getSelectedItem().toString().split(" - ")[0].trim()); }
        catch (Exception e) { return 1; }
    }

    private String limpiar(String texto, String ph) {
        if (texto == null) return "";
        texto = texto.trim();
        if (texto.equals(ph)) return "";
        return texto;
    }

    private void cargarRoles() {
        rol_cb.removeAllItems();
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.ResultSet rs = cn.createStatement().executeQuery("SELECT id, nombre FROM roles ORDER BY id");
            boolean hay = false;
            while (rs.next()) { hay = true; rol_cb.addItem(rs.getInt("id") + " - " + rs.getString("nombre")); }
            rs.close(); cn.close();
            if (!hay) throw new Exception("Sin roles");
        } catch (Exception e) {
            // Si no tienes tabla roles, usa estos por defecto
            rol_cb.removeAllItems();
            rol_cb.addItem("1 - Administrador");
            rol_cb.addItem("2 - Empleado");
            rol_cb.addItem("3 - Recepcionista");
        }
    }

    private void agregarBT() {
        String usuario = limpiar(usuario_txt.getText(), "Nombre de usuario");
        String contra = new String(contrasena_txt.getPassword()).trim();
        if (contra.equals("••••••••")) contra = "";
        if (usuario.isEmpty() || contra.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Usuario y contraseña son obligatorios");
            return;
        }
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("INSERT INTO usuarios (id_rol, usuario, CONTRASEÑA) VALUES (?, ?, ?)");
            ps.setInt(1, getIdRol());
            ps.setString(2, usuario);
            ps.setString(3, contra);
            ps.executeUpdate();
            ps.close(); cn.close();
            JOptionPane.showMessageDialog(this, "Usuario agregado");
            cargarTabla();
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + e.getMessage());
        }
    }

    private void actualizarBT() {
        int filaVista = usuarios_tb.getSelectedRow();
        if (filaVista == -1) { JOptionPane.showMessageDialog(this, "Selecciona un usuario"); return; }
        int fila = usuarios_tb.convertRowIndexToModel(filaVista);
        int id = (int) usuarios_tb.getModel().getValueAt(fila, 0);
        String usuario = limpiar(usuario_txt.getText(), "Nombre de usuario");
        String contra = new String(contrasena_txt.getPassword()).trim();
        if (usuario.isEmpty()) { JOptionPane.showMessageDialog(this, "El usuario no puede estar vacío"); return; }
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps;
            if (contra.isEmpty() || contra.equals("••••••••")) {
                // Si no cambió la contraseña, no la toca
                ps = cn.prepareStatement("UPDATE usuarios SET id_rol=?, usuario=? WHERE id=?");
                ps.setInt(1, getIdRol());
                ps.setString(2, usuario);
                ps.setInt(3, id);
            } else {
                ps = cn.prepareStatement("UPDATE usuarios SET id_rol=?, usuario=?, CONTRASEÑA=? WHERE id=?");
                ps.setInt(1, getIdRol());
                ps.setString(2, usuario);
                ps.setString(3, contra);
                ps.setInt(4, id);
            }
            ps.executeUpdate();
            ps.close(); cn.close();
            JOptionPane.showMessageDialog(this, "Usuario actualizado");
            cargarTabla();
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminarBT() {
        int filaVista = usuarios_tb.getSelectedRow();
        if (filaVista == -1) { JOptionPane.showMessageDialog(this, "Selecciona un usuario"); return; }
        int fila = usuarios_tb.convertRowIndexToModel(filaVista);
        int id = (int) usuarios_tb.getModel().getValueAt(fila, 0);
        String usuario = usuarios_tb.getModel().getValueAt(fila, 1).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar " + usuario + "?", "Eliminar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("DELETE FROM usuarios WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close(); cn.close();
            JOptionPane.showMessageDialog(this, "Usuario eliminado");
            cargarTabla();
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private void exportarBT() {
        if (usuarios_tb.getRowCount() == 0) { JOptionPane.showMessageDialog(this, "No hay usuarios para exportar"); return; }
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
        fc.setSelectedFile(new java.io.File("usuarios.csv"));
        if (fc.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.io.File archivo = fc.getSelectedFile();
        if (!archivo.getName().toLowerCase().endsWith(".csv")) archivo = new java.io.File(archivo.getAbsolutePath() + ".csv");
        try {
            java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(archivo));
            bw.write("\uFEFF");
            bw.write("ID;USUARIO;ROL;FECHA_CREACION"); bw.newLine();
            DefaultTableModel m = (DefaultTableModel) usuarios_tb.getModel();
            for (int i = 0; i < m.getRowCount(); i++) {
                bw.write(m.getValueAt(i, 0) + ";" + m.getValueAt(i, 1) + ";" + m.getValueAt(i, 2) + ";" + m.getValueAt(i, 4));
                bw.newLine();
            }
            bw.close();
            JOptionPane.showMessageDialog(this, "Exportado en: " + archivo.getAbsolutePath());
            java.awt.Desktop.getDesktop().open(archivo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al exportar: " + e.getMessage());
        }
    }

    private void cargarTabla() {
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        modelo.setColumnIdentifiers(new Object[]{"ID", "USUARIO", "ROL", "CONTRASEÑA", "FECHA"});
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.Statement st = cn.createStatement();
            // Intenta traer el nombre del rol, si no hay tabla roles, trae el id
            java.sql.ResultSet rs;
            try {
                rs = st.executeQuery("SELECT u.id, u.usuario, r.nombre as rol, u.CONTRASEÑA, u.fecha_creacion FROM usuarios u LEFT JOIN roles r ON u.id_rol = r.id ORDER BY u.id");
            } catch (Exception ex) {
                rs = st.executeQuery("SELECT id, usuario, id_rol as rol, CONTRASEÑA, fecha_creacion FROM usuarios ORDER BY id");
            }
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("id"), rs.getString("usuario"), rs.getObject("rol"), "••••••••", rs.getString("fecha_creacion")});
            }
            rs.close(); st.close(); cn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage());
        }
        usuarios_tb.setModel(modelo);
        if (sorterUsuarios == null) {
            sorterUsuarios = new javax.swing.table.TableRowSorter<>(modelo);
            usuarios_tb.setRowSorter(sorterUsuarios);
        } else {
            sorterUsuarios.setModel(modelo);
        }
        estilizarTodo();
        usuarios_tb.setRowSorter(sorterUsuarios);
        if (usuarios_tb.getColumnCount() > 0) {
            usuarios_tb.getColumnModel().getColumn(0).setMinWidth(0);
            usuarios_tb.getColumnModel().getColumn(0).setMaxWidth(0);
            usuarios_tb.getColumnModel().getColumn(0).setWidth(0);
        }
    }

    private void buscador() {
        if (sorterUsuarios == null) {
            sorterUsuarios = new javax.swing.table.TableRowSorter<>(usuarios_tb.getModel());
            usuarios_tb.setRowSorter(sorterUsuarios);
        }
        buscador_txt.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void filtrar() {
                String texto = buscador_txt.getText() != null ? buscador_txt.getText().trim() : "";
                if (texto.equals("Buscar usuario...") || texto.isEmpty()) sorterUsuarios.setRowFilter(null);
                else sorterUsuarios.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(texto)));
            }
            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });
    }

    private void configurarClickTabla() {
        usuarios_tb.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                int filaVista = usuarios_tb.getSelectedRow();
                if (filaVista < 0) return;
                int fila = usuarios_tb.convertRowIndexToModel(filaVista);
                DefaultTableModel m = (DefaultTableModel) usuarios_tb.getModel();
                usuario_txt.setText(m.getValueAt(fila, 1) != null ? m.getValueAt(fila, 1).toString() : "");
                usuario_txt.setForeground(new java.awt.Color(245, 245, 245));
                contrasena_txt.setText("••••••••");
                contrasena_txt.setForeground(new java.awt.Color(245, 245, 245));
                // Selecciona el rol
                String rolTexto = m.getValueAt(fila, 2) != null ? m.getValueAt(fila, 2).toString() : "";
                for (int i = 0; i < rol_cb.getItemCount(); i++) {
                    if (rol_cb.getItemAt(i).contains(rolTexto) || rolTexto.contains(rol_cb.getItemAt(i).split(" - ")[0])) {
                        rol_cb.setSelectedIndex(i); break;
                    }
                }
                if (e.getClickCount() == 2) {
                    if (JOptionPane.showConfirmDialog(formUsuarios.this, "¿Eliminar a " + m.getValueAt(fila, 1) + "?", "Eliminar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        eliminarBT();
                    }
                }
            }
        });
    }

    private void limpiarCampos() {
        java.awt.Color GRIS = new java.awt.Color(140, 140, 150);
        usuario_txt.setText("Nombre de usuario"); usuario_txt.setForeground(GRIS);
        contrasena_txt.setText("••••••••"); contrasena_txt.setForeground(GRIS);
    }

    private void agregarPlaceholder() {
        agregarPlaceholder(usuario_txt, "Nombre de usuario");
        agregarPlaceholder(contrasena_txt, "••••••••");
        agregarPlaceholder(buscador_txt, "Buscar usuario...");
    }

    private void agregarPlaceholder(javax.swing.JTextField txt, String ph) {
        java.awt.Color GRIS = new java.awt.Color(140, 140, 150);
        java.awt.Color BLANCO = new java.awt.Color(245, 245, 245);
        txt.setText(ph);
        txt.setForeground(GRIS);
        txt.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override public void focusGained(java.awt.event.FocusEvent e) {
                if (txt.getText().equals(ph)) { txt.setText(""); txt.setForeground(BLANCO); }
            }
            @Override public void focusLost(java.awt.event.FocusEvent e) {
                if (txt.getText().trim().isEmpty()) { txt.setText(ph); txt.setForeground(GRIS); }
            }
        });
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
