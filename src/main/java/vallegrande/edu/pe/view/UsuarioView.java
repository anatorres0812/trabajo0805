package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.UsuarioController;
import vallegrande.edu.pe.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UsuarioView extends JFrame {

    // ── Componentes ─────────────────────────────────────────────────────────
    private final JTable             tabla;
    private final DefaultTableModel  modelo;
    private final UsuarioController  controller = new UsuarioController();

    private final JTextField txtNombre   = new JTextField();
    private final JTextField txtCorreo   = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtAsunto   = new JTextField();

    private int idSeleccionado = -1;

    // ── Colores corporativos ─────────────────────────────────────────────────
    private static final Color COLOR_FONDO    = new Color(245, 247, 250);
    private static final Color COLOR_HEADER   = new Color(34,  85,  153);
    private static final Color COLOR_BTN_ADD  = new Color(34,  139,  34);
    private static final Color COLOR_BTN_UPD  = new Color(30,  100, 200);
    private static final Color COLOR_BTN_DEL  = new Color(200,  40,  40);

    // ────────────────────────────────────────────────────────────────────────
    public UsuarioView() {

        setTitle("Gestión de Usuarios");
        setSize(780, 540);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(10, 10));

        // ── HEADER ──────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel lblTitulo = new JLabel("👤  Módulo de Usuarios");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);

        JButton btnVolver = new JButton("← Inicio");
        btnVolver.setFocusPainted(false);
        btnVolver.setBackground(new Color(255, 255, 255, 50));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnVolver.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btnVolver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(e -> {
            new InicioView().setVisible(true);
            dispose();
        });

        header.add(lblTitulo, BorderLayout.WEST);
        header.add(btnVolver,  BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ── FORMULARIO ──────────────────────────────────────────────────────
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(COLOR_FONDO);
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.fill   = GridBagConstraints.HORIZONTAL;

        String[] labels  = {"Nombre", "Correo", "Teléfono", "Asunto"};
        JTextField[] flds = {txtNombre, txtCorreo, txtTelefono, txtAsunto};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = i * 2;  gbc.gridy = 0; gbc.weightx = 0;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
            panelForm.add(lbl, gbc);

            gbc.gridx = i * 2 + 1; gbc.weightx = 1;
            flds[i].setFont(new Font("Segoe UI", Font.PLAIN, 13));
            flds[i].setPreferredSize(new Dimension(130, 30));
            flds[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(180, 180, 180)),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)));
            panelForm.add(flds[i], gbc);
        }
        add(panelForm, BorderLayout.NORTH);

        // ── TABLA ───────────────────────────────────────────────────────────
        String[] columnas = {"ID", "Nombre", "Correo", "Teléfono", "Asunto"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(26);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(COLOR_HEADER);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setSelectionBackground(new Color(173, 216, 230));
        tabla.setGridColor(new Color(220, 220, 220));
        tabla.setColumnSelectionAllowed(false);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                idSeleccionado = (int) modelo.getValueAt(fila, 0);
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtCorreo.setText(modelo.getValueAt(fila, 2).toString());
                txtTelefono.setText(modelo.getValueAt(fila, 3).toString());
                txtAsunto.setText(modelo.getValueAt(fila, 4).toString());
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(scroll, BorderLayout.CENTER);

        // ── BOTONES ─────────────────────────────────────────────────────────
        JButton btnAgregar    = crearBoton("➕ Agregar",    COLOR_BTN_ADD);
        JButton btnActualizar = crearBoton("✏️ Actualizar", COLOR_BTN_UPD);
        JButton btnEliminar   = crearBoton("🗑️ Eliminar",   COLOR_BTN_DEL);
        JButton btnLimpiar    = crearBoton("🔄 Limpiar",    new Color(130, 130, 130));

        // Agregar
        btnAgregar.addActionListener(e -> {
            if (!validarCampos()) return;
            controller.insertarUsuario(
                    new Usuario(0, txtNombre.getText().trim(), txtCorreo.getText().trim(),
                            txtTelefono.getText().trim(), txtAsunto.getText().trim()));
            cargarDatos();
            limpiarCampos();
        });

        // Actualizar
        btnActualizar.addActionListener(e -> {
            if (idSeleccionado == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un registro para actualizar.");
                return;
            }
            if (!validarCampos()) return;
            controller.actualizarUsuario(
                    new Usuario(idSeleccionado, txtNombre.getText().trim(), txtCorreo.getText().trim(),
                            txtTelefono.getText().trim(), txtAsunto.getText().trim()));
            cargarDatos();
            limpiarCampos();
            idSeleccionado = -1;
        });

        // Eliminar
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) { JOptionPane.showMessageDialog(this, "Selecciona una fila."); return; }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar el registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                controller.eliminarUsuario((int) modelo.getValueAt(fila, 0));
                cargarDatos();
                limpiarCampos();
                idSeleccionado = -1;
            }
        });

        // Limpiar
        btnLimpiar.addActionListener(e -> { limpiarCampos(); idSeleccionado = -1;
            tabla.clearSelection(); });

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        panelBtn.setBackground(COLOR_FONDO);
        panelBtn.add(btnAgregar);
        panelBtn.add(btnActualizar);
        panelBtn.add(btnEliminar);
        panelBtn.add(btnLimpiar);
        add(panelBtn, BorderLayout.SOUTH);

        cargarDatos();
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty() || txtCorreo.getText().trim().isEmpty() ||
                txtTelefono.getText().trim().isEmpty() || txtAsunto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.");
            return false;
        }
        if (!txtTelefono.getText().trim().matches("\\d{7,15}")) {
            JOptionPane.showMessageDialog(this, "El teléfono debe contener entre 7 y 15 dígitos.");
            return false;
        }
        return true;
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        for (Usuario u : controller.obtenerUsuarios()) {
            modelo.addRow(new Object[]{
                    u.getId(), u.getNombre(), u.getCorreo(), u.getTelefono(), u.getAsunto()
            });
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtAsunto.setText("");
    }
}