package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InicioView extends JFrame {

    private static final Color COLOR_FONDO    = new Color(245, 247, 250);
    private static final Color COLOR_HEADER   = new Color(34,  85, 153);
    private static final Color COLOR_CARD     = Color.WHITE;
    private static final Color COLOR_BTN      = new Color(34,  85, 153);
    private static final Color COLOR_BTN_HOV  = new Color(22,  60, 120);

    public InicioView() {
        setTitle("Sistema de Gestión MVC");
        setSize(480, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout());

        // ── HEADER ──────────────────────────────────────────────────────────
        JPanel header = new JPanel(new GridLayout(3, 1, 0, 2));
        header.setBackground(COLOR_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblSistema = new JLabel("SISTEMA DE GESTIÓN MVC", JLabel.CENTER);
        lblSistema.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblSistema.setForeground(Color.WHITE);

        JLabel lblBienvenida = new JLabel("Bienvenido — gestiona tus módulos fácilmente", JLabel.CENTER);
        lblBienvenida.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblBienvenida.setForeground(new Color(200, 220, 255));

        JLabel lblEquipo = new JLabel("Equipo Valle Grande  •  POO MVC", JLabel.CENTER);
        lblEquipo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblEquipo.setForeground(new Color(170, 200, 240));

        header.add(lblSistema);
        header.add(lblBienvenida);
        header.add(lblEquipo);
        add(header, BorderLayout.NORTH);

        // ── CENTRO: tarjetas de módulos ──────────────────────────────────────
        JPanel centro = new JPanel(new GridLayout(2, 2, 16, 16));
        centro.setBackground(COLOR_FONDO);
        centro.setBorder(BorderFactory.createEmptyBorder(24, 30, 10, 30));

        centro.add(crearTarjeta("👤", "Usuarios",
                "Gestiona contactos y solicitudes",
                e -> abrirModulo(new UsuarioView())));

        // Tarjeta placeholder – puedes reemplazar con tus otras vistas
        centro.add(crearTarjeta("📦", "Productos",
                "Administra el catálogo",
                e -> JOptionPane.showMessageDialog(this,
                        "Módulo en construcción.", "Próximamente",
                        JOptionPane.INFORMATION_MESSAGE)));

        centro.add(crearTarjeta("💰", "Ventas",
                "Registra y consulta ventas",
                e -> JOptionPane.showMessageDialog(this,
                        "Módulo en construcción.", "Próximamente",
                        JOptionPane.INFORMATION_MESSAGE)));

        centro.add(crearTarjeta("📚", "Cursos",
                "Gestiona la oferta formativa",
                e -> JOptionPane.showMessageDialog(this,
                        "Módulo en construcción.", "Próximamente",
                        JOptionPane.INFORMATION_MESSAGE)));

        add(centro, BorderLayout.CENTER);

        // ── PIE ──────────────────────────────────────────────────────────────
        JLabel footer = new JLabel("Valle Grande  ·  Aplicación Desktop  ·  2025",
                JLabel.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(new Color(150, 150, 160));
        footer.setBorder(BorderFactory.createEmptyBorder(4, 0, 12, 0));
        add(footer, BorderLayout.SOUTH);
    }

    // ── Helper: crea una tarjeta de módulo ────────────────────────────────────
    private JPanel crearTarjeta(String icono, String nombre, String desc,
                                ActionListener accion) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(COLOR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225), 1, true),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));

        JLabel lblIcono = new JLabel(icono + "  " + nombre);
        lblIcono.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblIcono.setForeground(COLOR_BTN);

        JLabel lblDesc = new JLabel("<html>" + desc + "</html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDesc.setForeground(new Color(110, 110, 120));

        JButton btn = new JButton("Abrir →");
        btn.setFocusPainted(false);
        btn.setBackground(COLOR_BTN);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(accion);

        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(COLOR_BTN_HOV); }
            @Override public void mouseExited(MouseEvent e)  { btn.setBackground(COLOR_BTN); }
        });

        JPanel top = new JPanel(new GridLayout(2, 1, 0, 3));
        top.setBackground(COLOR_CARD);
        top.add(lblIcono);
        top.add(lblDesc);

        card.add(top, BorderLayout.CENTER);
        card.add(btn,  BorderLayout.SOUTH);

        return card;
    }

    // ── Abre un módulo y oculta el inicio ────────────────────────────────────
    private void abrirModulo(JFrame modulo) {
        modulo.setVisible(true);
        this.setVisible(false);
    }

    // ── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        // Look & Feel nativo del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new InicioView().setVisible(true));
    }
}