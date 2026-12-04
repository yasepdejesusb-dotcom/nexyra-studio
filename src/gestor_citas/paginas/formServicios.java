/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gestor_citas.paginas;


import gestor_citas.coneccion.coneccion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class formServicios extends javax.swing.JPanel {

    private javax.swing.JTable servicios_tb;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField nombre_txt;
    private javax.swing.JTextField precio_txt;
    private javax.swing.JTextField duracion_txt;
    private javax.swing.JTextField buscador_txt;
    private javax.swing.JButton agregar_bt;
    private javax.swing.JButton actualizar_bt;
    private javax.swing.JButton eliminar_bt;
    private javax.swing.JButton exportar_bt;
    private javax.swing.table.TableRowSorter<javax.swing.table.TableModel> sorterServicios;

    public formServicios() {
        initComponents();
        construirUI();
        estilizarTodo();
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
    // SIN margen afuera, para que no quede hueco con el marco de tu ventana principal
    this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

    javax.swing.JPanel panel = new javax.swing.JPanel();
    panel.setLayout(new java.awt.BorderLayout(0, 0));
    panel.setBackground(FONDO_PANEL);
    // SIN borde dorado adentro, tu ventana ya tiene uno. Solo padding interno
    panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 35, 25, 35));

    javax.swing.JPanel top = new javax.swing.JPanel();
    top.setLayout(new javax.swing.BoxLayout(top, javax.swing.BoxLayout.Y_AXIS));
    top.setOpaque(false);

    nombre_txt = new javax.swing.JTextField();
    precio_txt = new javax.swing.JTextField();
    javax.swing.JPanel fila1 = new javax.swing.JPanel(new java.awt.GridLayout(2, 2, 30, 6));
    fila1.setOpaque(false);
    fila1.add(crearLabelCyan("NOMBRE DEL SERVICIO"));
    fila1.add(crearLabelCyan("PRECIO"));
    fila1.add(nombre_txt);
    fila1.add(precio_txt);
    top.add(fila1);
    top.add(javax.swing.Box.createVerticalStrut(14));

    duracion_txt = new javax.swing.JTextField();
    buscador_txt = new javax.swing.JTextField();
    javax.swing.JPanel fila2 = new javax.swing.JPanel(new java.awt.GridLayout(2, 2, 30, 6));
    fila2.setOpaque(false);
    fila2.add(crearLabelCyan("DURACIÓN (MIN)"));
    fila2.add(crearLabelCyan("BUSCAR SERVICIO"));
    fila2.add(duracion_txt);
    fila2.add(buscador_txt);
    top.add(fila2);
    top.add(javax.swing.Box.createVerticalStrut(18));

    // CON EMOTES COMO EN CLIENTES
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

    servicios_tb = new javax.swing.JTable();
    jScrollPane1 = new javax.swing.JScrollPane(servicios_tb);
    // La tabla llena todo lo que queda, sin hueco abajo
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

        for (javax.swing.JTextField txt : new javax.swing.JTextField[]{nombre_txt, precio_txt, duracion_txt, buscador_txt}) {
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

        estiloBotonPastilla(exportar_bt, new java.awt.Color(59, 130, 246));
        estiloBotonPastilla(actualizar_bt, new java.awt.Color(245, 158, 11));
        estiloBotonPastilla(eliminar_bt, new java.awt.Color(239, 68, 68));
        estiloBotonPastilla(agregar_bt, new java.awt.Color(34, 197, 94));

        servicios_tb.setRowHeight(36);
        servicios_tb.setShowGrid(false);
        servicios_tb.setBackground(FONDO);
        servicios_tb.setForeground(BLANCO);
        servicios_tb.setFont(new java.awt.Font("Segoe UI", 0, 13));
        servicios_tb.setSelectionBackground(CYAN);
        servicios_tb.setSelectionForeground(new java.awt.Color(10, 10, 10));
        servicios_tb.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.table.JTableHeader header = servicios_tb.getTableHeader();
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

        servicios_tb.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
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
                    if (column == 2) c.setForeground(new java.awt.Color(110, 220, 130));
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
    // Borde simple, NO pinta nada encima del texto
    btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 14, 8, 14));
}

    private String limpiar(String texto, String ph) {
        if (texto == null) return "";
        texto = texto.trim();
        if (texto.equals(ph)) return "";
        return texto;
    }

    private void agregarBT() {
        String nombre = limpiar(nombre_txt.getText(), "Nombre del servicio");
        String precioStr = limpiar(precio_txt.getText(), "Ej: 50000");
        String duracionStr = limpiar(duracion_txt.getText(), "Ej: 60");
        if (nombre.isEmpty() || precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y precio son obligatorios");
            return;
        }
        try {
            double precio = Double.parseDouble(precioStr.replace(",", "."));
            int duracion = duracionStr.isEmpty() ? 0 : Integer.parseInt(duracionStr);
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("INSERT INTO servicios (nombre, precio, duracion) VALUES (?, ?, ?)");
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, duracion);
            ps.executeUpdate();
            ps.close(); cn.close();
            JOptionPane.showMessageDialog(this, "Servicio agregado");
            cargarTabla();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio y duración deben ser números");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + e.getMessage());
        }
    }

    private void actualizarBT() {
        int filaVista = servicios_tb.getSelectedRow();
        if (filaVista == -1) { JOptionPane.showMessageDialog(this, "Selecciona un servicio"); return; }
        int fila = servicios_tb.convertRowIndexToModel(filaVista);
        int id = (int) servicios_tb.getModel().getValueAt(fila, 0);
        String nombre = limpiar(nombre_txt.getText(), "Nombre del servicio");
        String precioStr = limpiar(precio_txt.getText(), "Ej: 50000");
        String duracionStr = limpiar(duracion_txt.getText(), "Ej: 60");
        if (nombre.isEmpty() || precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y precio son obligatorios");
            return;
        }
        try {
            double precio = Double.parseDouble(precioStr.replace(",", "."));
            int duracion = duracionStr.isEmpty() ? 0 : Integer.parseInt(duracionStr);
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("UPDATE servicios SET nombre=?, precio=?, duracion=? WHERE id=?");
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, duracion);
            ps.setInt(4, id);
            ps.executeUpdate();
            ps.close(); cn.close();
            JOptionPane.showMessageDialog(this, "Servicio actualizado");
            cargarTabla();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio y duración deben ser números");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminarBT() {
        int filaVista = servicios_tb.getSelectedRow();
        if (filaVista == -1) { JOptionPane.showMessageDialog(this, "Selecciona un servicio"); return; }
        int fila = servicios_tb.convertRowIndexToModel(filaVista);
        int id = (int) servicios_tb.getModel().getValueAt(fila, 0);
        String nombre = servicios_tb.getModel().getValueAt(fila, 1).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar " + nombre + "?", "Eliminar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("DELETE FROM servicios WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close(); cn.close();
            JOptionPane.showMessageDialog(this, "Servicio eliminado");
            cargarTabla();
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private void exportarBT() {
        if (servicios_tb.getRowCount() == 0) { JOptionPane.showMessageDialog(this, "No hay servicios para exportar"); return; }
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
        fc.setSelectedFile(new java.io.File("servicios.csv"));
        if (fc.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.io.File archivo = fc.getSelectedFile();
        if (!archivo.getName().toLowerCase().endsWith(".csv")) archivo = new java.io.File(archivo.getAbsolutePath() + ".csv");
        try {
            java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(archivo));
            bw.write("\uFEFF");
            bw.write("ID;NOMBRE;PRECIO;DURACION"); bw.newLine();
            DefaultTableModel m = (DefaultTableModel) servicios_tb.getModel();
            for (int i = 0; i < m.getRowCount(); i++) {
                bw.write(m.getValueAt(i, 0) + ";" + m.getValueAt(i, 1) + ";" + m.getValueAt(i, 2) + ";" + m.getValueAt(i, 3));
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
        modelo.setColumnIdentifiers(new Object[]{"ID", "NOMBRE", "PRECIO", "DURACIÓN"});
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.Statement st = cn.createStatement();
            java.sql.ResultSet rs = st.executeQuery("SELECT id, nombre, precio, duracion FROM servicios ORDER BY id");
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("id"), rs.getString("nombre"), rs.getDouble("precio"), rs.getInt("duracion")});
            }
            rs.close(); st.close(); cn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage());
        }
        servicios_tb.setModel(modelo);
        if (sorterServicios == null) {
            sorterServicios = new javax.swing.table.TableRowSorter<>(modelo);
            servicios_tb.setRowSorter(sorterServicios);
        } else {
            sorterServicios.setModel(modelo);
        }
        estilizarTodo();
        servicios_tb.setRowSorter(sorterServicios);
        if (servicios_tb.getColumnCount() > 0) {
            servicios_tb.getColumnModel().getColumn(0).setMinWidth(0);
            servicios_tb.getColumnModel().getColumn(0).setMaxWidth(0);
            servicios_tb.getColumnModel().getColumn(0).setWidth(0);
        }
    }

    private void buscador() {
        if (sorterServicios == null) {
            sorterServicios = new javax.swing.table.TableRowSorter<>(servicios_tb.getModel());
            servicios_tb.setRowSorter(sorterServicios);
        }
        buscador_txt.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void filtrar() {
                String texto = buscador_txt.getText() != null ? buscador_txt.getText().trim() : "";
                if (texto.equals("Buscar servicio...") || texto.isEmpty()) sorterServicios.setRowFilter(null);
                else sorterServicios.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(texto)));
            }
            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });
    }

    private void configurarClickTabla() {
        servicios_tb.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                int filaVista = servicios_tb.getSelectedRow();
                if (filaVista < 0) return;
                int fila = servicios_tb.convertRowIndexToModel(filaVista);
                DefaultTableModel m = (DefaultTableModel) servicios_tb.getModel();
                nombre_txt.setText(m.getValueAt(fila, 1) != null ? m.getValueAt(fila, 1).toString() : "");
                nombre_txt.setForeground(new java.awt.Color(245, 245, 245));
                precio_txt.setText(m.getValueAt(fila, 2) != null ? m.getValueAt(fila, 2).toString() : "");
                precio_txt.setForeground(new java.awt.Color(245, 245, 245));
                duracion_txt.setText(m.getValueAt(fila, 3) != null ? m.getValueAt(fila, 3).toString() : "");
                duracion_txt.setForeground(new java.awt.Color(245, 245, 245));
                if (e.getClickCount() == 2) {
                    if (JOptionPane.showConfirmDialog(formServicios.this, "¿Eliminar a " + m.getValueAt(fila, 1) + "?", "Eliminar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        eliminarBT();
                    }
                }
            }
        });
    }

    private void limpiarCampos() {
        java.awt.Color GRIS = new java.awt.Color(140, 140, 150);
        nombre_txt.setText("Nombre del servicio"); nombre_txt.setForeground(GRIS);
        precio_txt.setText("Ej: 50000"); precio_txt.setForeground(GRIS);
        duracion_txt.setText("Ej: 60"); duracion_txt.setForeground(GRIS);
    }

    private void agregarPlaceholder() {
        agregarPlaceholder(nombre_txt, "Nombre del servicio");
        agregarPlaceholder(precio_txt, "Ej: 50000");
        agregarPlaceholder(duracion_txt, "Ej: 60");
        agregarPlaceholder(buscador_txt, "Buscar servicio...");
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
