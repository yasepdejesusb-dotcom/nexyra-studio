/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gestor_citas;
import gestor_citas.coneccion.coneccion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class formConfiguracion extends javax.swing.JPanel {

    private javax.swing.JTextField nombre_txt;
    private javax.swing.JTextField telefono_txt;
    private javax.swing.JTextField direccion_txt;
    private javax.swing.JComboBox<String> apertura_cb;
    private javax.swing.JComboBox<String> cierre_cb;
    private javax.swing.JComboBox<String> tema_cb;
    private javax.swing.JCheckBox notif_check;
    private javax.swing.JCheckBox cruce_check;
    private javax.swing.JTable usuarios_tb;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JButton guardar_bt;
    private javax.swing.JButton backup_bt;
    private javax.swing.JButton restaurar_bt;
    private javax.swing.JButton limpiar_bt;
    private javax.swing.JButton cambiarRol_bt;

    private String temaActual = "Oscuro Elegante";
    private boolean cargandoTema = false;

    public formConfiguracion() {
        initComponents();
        construirUI();
        estilizarTodo();
        crearTablaConfigSiNoExiste();
        cargarConfig();
        cargarUsuarios();
        agregarPlaceholder();
    }

    private void construirUI() {
        this.removeAll();
        this.setLayout(new java.awt.BorderLayout());
        this.setBackground(new java.awt.Color(10, 10, 10));

        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new java.awt.BorderLayout(0, 0));
        panel.setBackground(new java.awt.Color(14, 22, 42));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 35, 25, 35));

        javax.swing.JPanel topTitulo = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        topTitulo.setOpaque(false);
        javax.swing.JLabel titulo = new javax.swing.JLabel("CONFIGURACION DEL SISTEMA");
        titulo.setForeground(new java.awt.Color(232, 200, 116));
        titulo.setFont(new java.awt.Font("Segoe UI", 1, 20));
        topTitulo.add(titulo);
        javax.swing.JLabel sub = new javax.swing.JLabel("  -  Personaliza NEXYRA STUDIO, usuarios, horarios y copias de seguridad");
        sub.setForeground(new java.awt.Color(140, 140, 150));
        sub.setFont(new java.awt.Font("Segoe UI", 0, 12));
        topTitulo.add(sub);
        panel.add(topTitulo, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel centro = new javax.swing.JPanel();
        centro.setLayout(new java.awt.GridLayout(1, 2, 25, 0));
        centro.setOpaque(false);
        centro.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 0, 0, 0));

        javax.swing.JPanel izq = new javax.swing.JPanel();
        izq.setLayout(new java.awt.GridLayout(0, 1, 0, 5));
        izq.setOpaque(false);
        izq.add(crearTituloSeccion("DATOS DEL NEGOCIO"));
        nombre_txt = new javax.swing.JTextField();
        telefono_txt = new javax.swing.JTextField();
        direccion_txt = new javax.swing.JTextField();
        izq.add(crearLabelCyan("NOMBRE DEL NEGOCIO"));
        izq.add(nombre_txt);
        izq.add(crearLabelCyan("TELEFONO"));
        izq.add(telefono_txt);
        izq.add(crearLabelCyan("DIRECCION"));
        izq.add(direccion_txt);

        izq.add(crearTituloSeccion("HORARIO DE ATENCION"));
        javax.swing.JPanel filaHora = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 15, 0));
        filaHora.setOpaque(false);
        apertura_cb = new javax.swing.JComboBox<>();
        cierre_cb = new javax.swing.JComboBox<>();
        for (int h = 6; h <= 21; h++) {
            apertura_cb.addItem(String.format("%02d:00", h));
            cierre_cb.addItem(String.format("%02d:00", h));
        }
        javax.swing.JPanel colA = new javax.swing.JPanel();
        colA.setLayout(new java.awt.GridLayout(0, 1, 0, 5)); colA.setOpaque(false);
        colA.add(crearLabelCyan("APERTURA")); colA.add(apertura_cb);
        javax.swing.JPanel colC = new javax.swing.JPanel();
        colC.setLayout(new java.awt.GridLayout(0, 1, 0, 5)); colC.setOpaque(false);
        colC.add(crearLabelCyan("CIERRE")); colC.add(cierre_cb);
        filaHora.add(colA); filaHora.add(colC);
        izq.add(filaHora);

        izq.add(crearTituloSeccion("SISTEMA"));
        tema_cb = new javax.swing.JComboBox<>(new String[]{"Oscuro Elegante", "Claro", "Dorado Premium"});
        notif_check = new javax.swing.JCheckBox(" Mostrar avisos y notificaciones");
        cruce_check = new javax.swing.JCheckBox(" No permitir citas cruzadas (mismo empleado y hora)");
        cruce_check.setSelected(true);
        izq.add(crearLabelCyan("TEMA"));
        izq.add(tema_cb);
        izq.add(notif_check);
        izq.add(cruce_check);

        guardar_bt = new javax.swing.JButton("GUARDAR CONFIGURACION");
        backup_bt = new javax.swing.JButton("COPIA DE SEGURIDAD");
        restaurar_bt = new javax.swing.JButton("RESTAURAR");
        limpiar_bt = new javax.swing.JButton("LIMPIAR CITAS VIEJAS");
        javax.swing.JPanel filaBtn1 = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        filaBtn1.setOpaque(false);
        filaBtn1.add(guardar_bt); filaBtn1.add(backup_bt);
        izq.add(filaBtn1);
        javax.swing.JPanel filaBtn2 = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        filaBtn2.setOpaque(false);
        filaBtn2.add(restaurar_bt); filaBtn2.add(limpiar_bt);
        izq.add(filaBtn2);

        javax.swing.JPanel der = new javax.swing.JPanel();
        der.setLayout(new java.awt.BorderLayout(0, 10));
        der.setOpaque(false);
        der.add(crearTituloSeccion("USUARIOS Y PERMISOS"), java.awt.BorderLayout.NORTH);
        usuarios_tb = new javax.swing.JTable();
        scroll = new javax.swing.JScrollPane(usuarios_tb);
        scroll.setPreferredSize(new java.awt.Dimension(400, 320));
        der.add(scroll, java.awt.BorderLayout.CENTER);
        javax.swing.JPanel abajoDer = new javax.swing.JPanel();
        abajoDer.setLayout(new java.awt.GridLayout(0, 1, 0, 5));
        abajoDer.setOpaque(false);
        javax.swing.JLabel info = new javax.swing.JLabel("<html><b>Permisos:</b><br>- <b>Administrador:</b> puede todo, borrar y configurar<br>- <b>Empleado:</b> solo ver y agregar citas<br>- <b>Recepcionista:</b> ver, agregar y modificar citas</html>");
        info.setForeground(new java.awt.Color(180, 180, 190));
        info.setFont(new java.awt.Font("Segoe UI", 0, 12));
        abajoDer.add(info);
        cambiarRol_bt = new javax.swing.JButton("CAMBIAR ROL DEL USUARIO SELECCIONADO");
        abajoDer.add(cambiarRol_bt);
        der.add(abajoDer, java.awt.BorderLayout.SOUTH);

        centro.add(izq);
        centro.add(der);
        panel.add(centro, java.awt.BorderLayout.CENTER);
        this.add(panel, java.awt.BorderLayout.CENTER);

        guardar_bt.addActionListener(e -> guardarConfig());
        backup_bt.addActionListener(e -> hacerBackup());
        restaurar_bt.addActionListener(e -> restaurarBackup());
        limpiar_bt.addActionListener(e -> limpiarCitasViejas());
        cambiarRol_bt.addActionListener(e -> cambiarRol());
        tema_cb.addActionListener(e -> cambiarTema());

        this.revalidate(); this.repaint();
    }

    private javax.swing.JLabel crearLabelCyan(String t) {
        javax.swing.JLabel l = new javax.swing.JLabel(t);
        l.setForeground(new java.awt.Color(0, 229, 255));
        l.setFont(new java.awt.Font("Segoe UI", 1, 11));
        return l;
    }

    private javax.swing.JLabel crearTituloSeccion(String t) {
        javax.swing.JLabel l = new javax.swing.JLabel(t);
        l.setForeground(new java.awt.Color(232, 200, 116));
        l.setFont(new java.awt.Font("Segoe UI", 1, 14));
        l.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 8, 0));
        return l;
    }

    // ===== COLORES SEGUN TEMA =====
    private java.awt.Color colorFondo() {
        if (temaActual.equals("Claro")) return new java.awt.Color(240, 242, 245);
        if (temaActual.equals("Dorado Premium")) return new java.awt.Color(28, 22, 10);
        return new java.awt.Color(14, 22, 42);
    }
    private java.awt.Color colorFondoTxt() {
        if (temaActual.equals("Claro")) return new java.awt.Color(255, 255, 255);
        if (temaActual.equals("Dorado Premium")) return new java.awt.Color(45, 35, 15);
        return new java.awt.Color(18, 30, 58);
    }
    private java.awt.Color colorTexto() {
        if (temaActual.equals("Claro")) return new java.awt.Color(30, 30, 30);
        if (temaActual.equals("Dorado Premium")) return new java.awt.Color(255, 240, 200);
        return new java.awt.Color(220, 230, 245);
    }
    private java.awt.Color colorAcento() {
        if (temaActual.equals("Claro")) return new java.awt.Color(0, 120, 200);
        if (temaActual.equals("Dorado Premium")) return new java.awt.Color(232, 200, 116);
        return new java.awt.Color(0, 229, 255);
    }

    private void estilizarTodo() {
        java.awt.Color FONDO_TXT = colorFondoTxt();
        java.awt.Color BLANCO = colorTexto();
        java.awt.Color CYAN = colorAcento();
        java.awt.Color FONDO = colorFondo();
        java.awt.Color FONDO2;
        if (temaActual.equals("Claro")) FONDO2 = new java.awt.Color(225, 228, 232);
        else if (temaActual.equals("Dorado Premium")) FONDO2 = new java.awt.Color(38, 30, 14);
        else FONDO2 = new java.awt.Color(18, 28, 52);

        this.setBackground(FONDO);
        // Pinta todos los paneles del tema
        pintarPaneles(this, FONDO);

        for (javax.swing.JTextField txt : new javax.swing.JTextField[]{nombre_txt, telefono_txt, direccion_txt}) {
            txt.setBackground(FONDO_TXT);
            if (!txt.getText().equals("Nombre del negocio") && !txt.getText().equals("Telefono") && !txt.getText().equals("Direccion")) txt.setForeground(BLANCO);
            txt.setCaretColor(CYAN);
            txt.setFont(new java.awt.Font("Segoe UI", 0, 13));
            txt.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(35, 55, 95), 1),
                javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12)));
            txt.setPreferredSize(new java.awt.Dimension(280, 38));
            txt.setMaximumSize(new java.awt.Dimension(1000, 38));
        }
        javax.swing.JComboBox<String>[] combos = new javax.swing.JComboBox[]{apertura_cb, cierre_cb, tema_cb};
        for (javax.swing.JComboBox<String> cb : combos) {
            cb.setBackground(FONDO_TXT);
            cb.setForeground(BLANCO);
            cb.setFont(new java.awt.Font("Segoe UI", 0, 13));
            cb.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(35, 55, 95), 1));
            cb.setPreferredSize(new java.awt.Dimension(150, 38));
            cb.setMaximumSize(new java.awt.Dimension(1000, 38));
            cb.setRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                    super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    setBackground(isSelected ? CYAN : FONDO_TXT);
                    setForeground(isSelected ? new java.awt.Color(10, 10, 10) : BLANCO);
                    setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
                    return this;
                }
            });
        }
        for (javax.swing.JCheckBox ch : new javax.swing.JCheckBox[]{notif_check, cruce_check}) {
            ch.setBackground(FONDO);
            ch.setForeground(BLANCO);
            ch.setFont(new java.awt.Font("Segoe UI", 0, 12));
            ch.setFocusPainted(false);
        }
        estiloBoton(guardar_bt, new java.awt.Color(34, 197, 94));
        estiloBoton(backup_bt, new java.awt.Color(59, 130, 246));
        estiloBoton(restaurar_bt, new java.awt.Color(245, 158, 11));
        estiloBoton(limpiar_bt, new java.awt.Color(239, 68, 68));
        estiloBoton(cambiarRol_bt, new java.awt.Color(168, 85, 247));

        usuarios_tb.setRowHeight(36);
        usuarios_tb.setShowGrid(false);
        usuarios_tb.setBackground(FONDO);
        usuarios_tb.setForeground(BLANCO);
        usuarios_tb.setFont(new java.awt.Font("Segoe UI", 0, 13));
        usuarios_tb.setSelectionBackground(CYAN);
        usuarios_tb.setSelectionForeground(new java.awt.Color(10, 10, 10));
        usuarios_tb.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        javax.swing.table.JTableHeader h = usuarios_tb.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new java.awt.Dimension(0, 38));
        h.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                javax.swing.JLabel lbl = new javax.swing.JLabel(value != null ? value.toString() : "", javax.swing.SwingConstants.CENTER);
                lbl.setOpaque(true); lbl.setBackground(CYAN); lbl.setForeground(new java.awt.Color(10, 10, 10));
                lbl.setFont(new java.awt.Font("Segoe UI", 1, 12));
                return lbl;
            }
        });
        usuarios_tb.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                if (isSelected) { c.setBackground(CYAN); c.setForeground(new java.awt.Color(10, 10, 10)); }
                else { c.setBackground(row % 2 == 0 ? FONDO : FONDO2); c.setForeground(BLANCO); }
                setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });
        scroll.getViewport().setBackground(FONDO);
        scroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(35, 55, 95), 1));
    }

    private void pintarPaneles(java.awt.Container cont, java.awt.Color fondo) {
        for (java.awt.Component c : cont.getComponents()) {
            if (c instanceof javax.swing.JPanel) {
                c.setBackground(fondo);
                pintarPaneles((java.awt.Container) c, fondo);
            } else if (c instanceof javax.swing.JScrollPane) {
                ((javax.swing.JScrollPane) c).getViewport().setBackground(fondo);
                pintarPaneles((java.awt.Container) c, fondo);
            } else if (c instanceof javax.swing.JViewport) {
                c.setBackground(fondo);
            }
        }
    }

    private void estiloBoton(javax.swing.JButton btn, java.awt.Color fondo) {
        btn.setForeground(java.awt.Color.WHITE);
        btn.setBackground(fondo);
        btn.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 16, 10, 16));
        // Evita duplicar listeners si se llama estilizarTodo varias veces
        for (java.awt.event.MouseListener ml : btn.getMouseListeners()) {
            if (ml.getClass().getName().contains("formConfiguracion")) btn.removeMouseListener(ml);
        }
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(fondo.brighter()); }
            @Override public void mouseExited(java.awt.event.MouseEvent e) { btn.setBackground(fondo); }
        });
    }

    private void crearTablaConfigSiNoExiste() {
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            cn.createStatement().executeUpdate("CREATE TABLE IF NOT EXISTS configuracion (id INT PRIMARY KEY, nombre VARCHAR(100), telefono VARCHAR(30), direccion VARCHAR(200), apertura VARCHAR(10), cierre VARCHAR(10), tema VARCHAR(30), notificaciones TINYINT(1), evitar_cruce TINYINT(1))");
            java.sql.ResultSet rs = cn.createStatement().executeQuery("SELECT COUNT(*) c FROM configuracion WHERE id=1");
            rs.next();
            if (rs.getInt("c") == 0) {
                cn.createStatement().executeUpdate("INSERT INTO configuracion VALUES (1,'NEXYRA STUDIO','310 123 4567','Monteria, Cordoba','08:00','19:00','Oscuro Elegante',1,1)");
            }
            cn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void cargarConfig() {
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.ResultSet rs = cn.createStatement().executeQuery("SELECT * FROM configuracion WHERE id=1");
            if (rs.next()) {
                nombre_txt.setText(rs.getString("nombre"));
                telefono_txt.setText(rs.getString("telefono"));
                direccion_txt.setText(rs.getString("direccion"));
                apertura_cb.setSelectedItem(rs.getString("apertura"));
                cierre_cb.setSelectedItem(rs.getString("cierre"));
                cargandoTema = true;
                temaActual = rs.getString("tema") != null ? rs.getString("tema") : "Oscuro Elegante";
                tema_cb.setSelectedItem(temaActual);
                cargandoTema = false;
                notif_check.setSelected(rs.getInt("notificaciones") == 1);
                cruce_check.setSelected(rs.getInt("evitar_cruce") == 1);
                nombre_txt.setForeground(new java.awt.Color(245, 245, 245));
                telefono_txt.setForeground(new java.awt.Color(245, 245, 245));
                direccion_txt.setForeground(new java.awt.Color(245, 245, 245));
                estilizarTodo();
            }
            cn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void guardarConfig() {
        String nombre = nombre_txt.getText().trim();
        if (nombre.isEmpty() || nombre.equals("Nombre del negocio")) { JOptionPane.showMessageDialog(this, "Escribe el nombre del negocio"); return; }
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("UPDATE configuracion SET nombre=?, telefono=?, direccion=?, apertura=?, cierre=?, tema=?, notificaciones=?, evitar_cruce=? WHERE id=1");
            ps.setString(1, nombre);
            ps.setString(2, telefono_txt.getText().trim());
            ps.setString(3, direccion_txt.getText().trim());
            ps.setString(4, apertura_cb.getSelectedItem().toString());
            ps.setString(5, cierre_cb.getSelectedItem().toString());
            ps.setString(6, temaActual);
            ps.setInt(7, notif_check.isSelected() ? 1 : 0);
            ps.setInt(8, cruce_check.isSelected() ? 1 : 0);
            ps.executeUpdate();
            cn.close();
            JOptionPane.showMessageDialog(this, "Configuracion guardada: " + nombre + " - Tema: " + temaActual);
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void cargarUsuarios() {
        DefaultTableModel m = new DefaultTableModel() {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        m.setColumnIdentifiers(new Object[]{"ID", "USUARIO", "ROL"});
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.ResultSet rs;
            try {
                rs = cn.createStatement().executeQuery("SELECT u.id, u.usuario, r.nombre as rol FROM usuarios u LEFT JOIN roles r ON u.id_rol=r.id ORDER BY u.id");
            } catch (Exception ex) {
                rs = cn.createStatement().executeQuery("SELECT id, usuario, id_rol as rol FROM usuarios ORDER BY id");
            }
            while (rs.next()) m.addRow(new Object[]{rs.getInt("id"), rs.getString("usuario"), rs.getObject("rol")});
            cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        usuarios_tb.setModel(m);
        estilizarTodo();
        if (usuarios_tb.getColumnCount() > 0) {
            usuarios_tb.getColumnModel().getColumn(0).setMinWidth(0);
            usuarios_tb.getColumnModel().getColumn(0).setMaxWidth(0);
            usuarios_tb.getColumnModel().getColumn(0).setWidth(0);
        }
    }

    private void cambiarRol() {
        int fila = usuarios_tb.getSelectedRow();
        if (fila == -1) { JOptionPane.showMessageDialog(this, "Selecciona un usuario"); return; }
        int id = (int) usuarios_tb.getModel().getValueAt(fila, 0);
        String usuario = usuarios_tb.getModel().getValueAt(fila, 1).toString();
        String[] roles = {"1 - Administrador", "2 - Empleado", "3 - Recepcionista"};
        String nuevo = (String) JOptionPane.showInputDialog(this, "Nuevo rol para " + usuario, "Cambiar Rol", JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
        if (nuevo == null) return;
        int idRol = Integer.parseInt(nuevo.split(" - ")[0]);
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("UPDATE usuarios SET id_rol=? WHERE id=?");
            ps.setInt(1, idRol); ps.setInt(2, id);
            ps.executeUpdate(); cn.close();
            JOptionPane.showMessageDialog(this, "Rol de " + usuario + " cambiado a " + nuevo);
            cargarUsuarios();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    // ===== AHORA SI CAMBIA DE VERDAD =====
    private void cambiarTema() {
        if (cargandoTema) return;
        if (tema_cb.getSelectedItem() == null) return;
        temaActual = tema_cb.getSelectedItem().toString();
        estilizarTodo();
        this.revalidate();
        this.repaint();
    }

    private void hacerBackup() {
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
        fc.setSelectedFile(new java.io.File("backup_nexyra_" + java.time.LocalDate.now() + ".sql"));
        if (fc.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.io.File archivo = fc.getSelectedFile();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("-- Backup NEXYRA STUDIO - ").append(java.time.LocalDate.now()).append("\n\n");
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            String[] tablas = {"clientes", "empleados", "servicios", "citas", "usuarios", "configuracion"};
            for (String tabla : tablas) {
                try {
                    java.sql.Statement st = cn.createStatement();
                    java.sql.ResultSet rs = st.executeQuery("SELECT * FROM " + tabla);
                    java.sql.ResultSetMetaData meta = rs.getMetaData();
                    sb.append("-- Tabla ").append(tabla).append("\n");
                    while (rs.next()) {
                        sb.append("INSERT INTO ").append(tabla).append(" VALUES (");
                        for (int i = 1; i <= meta.getColumnCount(); i++) {
                            Object v = rs.getObject(i);
                            if (v == null) sb.append("NULL");
                            else if (v instanceof Number) sb.append(v);
                            else sb.append("'").append(v.toString().replace("'", "''")).append("'");
                            if (i < meta.getColumnCount()) sb.append(", ");
                        }
                        sb.append(");\n");
                    }
                    sb.append("\n");
                    rs.close(); st.close();
                } catch (Exception ignored) {}
            }
            cn.close();
            java.nio.file.Files.write(archivo.toPath(), sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            JOptionPane.showMessageDialog(this, "Copia guardada en:\n" + archivo.getAbsolutePath());
            java.awt.Desktop.getDesktop().open(archivo);
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error backup: " + e.getMessage()); }
    }

    private void restaurarBackup() {
        JOptionPane.showMessageDialog(this, "Para restaurar, abre el archivo .sql en tu MariaDB / HeidiSQL / phpMyAdmin y ejecútalo.");
    }

    private void limpiarCitasViejas() {
        int r = JOptionPane.showConfirmDialog(this, "Eliminar citas CANCELADAS y de hace mas de 90 dias?", "Limpiar", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) return;
        try {
            coneccion bd = new coneccion();
            java.sql.Connection cn = bd.iniciar();
            java.sql.PreparedStatement ps = cn.prepareStatement("DELETE FROM citas WHERE estado='CANCELADA' OR fecha < DATE_SUB(CURDATE(), INTERVAL 90 DAY)");
            int n = ps.executeUpdate();
            cn.close();
            JOptionPane.showMessageDialog(this, "Se limpiaron " + n + " citas viejas / canceladas");
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void agregarPlaceholder() {
        agregarPlaceholder(nombre_txt, "Nombre del negocio");
        agregarPlaceholder(telefono_txt, "Telefono");
        agregarPlaceholder(direccion_txt, "Direccion");
    }

    private void agregarPlaceholder(javax.swing.JTextField txt, String ph) {
        java.awt.Color GRIS = new java.awt.Color(140, 140, 150);
        java.awt.Color BLANCO = new java.awt.Color(245, 245, 245);
        if (txt.getText() == null || txt.getText().trim().isEmpty()) { txt.setText(ph); txt.setForeground(GRIS); }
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
