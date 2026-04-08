package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class MiniPaginaView extends JFrame {

    public MiniPaginaView() {
        setTitle("Sistema de Biblioteca - Portal Principal");
        setSize(750, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        // 🔵 HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(21, 67, 96));
        header.setPreferredSize(new Dimension(750, 80));
        header.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel titulo = new JLabel("📚 Sistema de Biblioteca");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setVerticalAlignment(SwingConstants.CENTER);

        JLabel logo = new JLabel(cargarLogoInstituto(56, 56));
        logo.setHorizontalAlignment(SwingConstants.RIGHT);
        logo.setVerticalAlignment(SwingConstants.CENTER);

        header.add(titulo, BorderLayout.WEST);
        header.add(logo, BorderLayout.EAST);

        // ⚪ CENTRO
        JPanel centro = new JPanel();
        centro.setBackground(Color.WHITE);
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));

        JLabel subtitulo = new JLabel("Panel Principal");
        subtitulo.setFont(new Font("Arial", Font.BOLD, 16));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descripcion1 = new JLabel("Gestione libros y préstamos fácilmente");
        descripcion1.setFont(new Font("Arial", Font.PLAIN, 13));
        descripcion1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descripcion2 = new JLabel("Sistema desarrollado con Java Swing");
        descripcion2.setFont(new Font("Arial", Font.PLAIN, 13));
        descripcion2.setAlignmentX(Component.CENTER_ALIGNMENT);

        centro.add(Box.createVerticalStrut(20));
        centro.add(subtitulo);
        centro.add(Box.createVerticalStrut(10));
        centro.add(descripcion1);
        centro.add(descripcion2);
        centro.add(Box.createVerticalStrut(30));

        // 🔘 BOTONES
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);

        JButton btnLibros = new JButton("📚 Libros");
        JButton btnPrestamos = new JButton("📖 Préstamos");
        JButton btnUsuarios = new JButton("👤 Usuarios");

        // Estilos
        btnLibros.setBackground(new Color(40, 116, 166));
        btnLibros.setForeground(Color.WHITE);

        btnPrestamos.setBackground(new Color(52, 152, 219));
        btnPrestamos.setForeground(Color.WHITE);

        btnUsuarios.setBackground(new Color(39, 174, 96));
        btnUsuarios.setForeground(Color.WHITE);

        btnLibros.setFocusPainted(false);
        btnPrestamos.setFocusPainted(false);
        btnUsuarios.setFocusPainted(false);

        // EVENTOS

        btnLibros.addActionListener(e -> {
            new LibroCrudView().setVisible(true);
            dispose();
        });

        btnPrestamos.addActionListener(e -> {
            new PrestamoCrudView().setVisible(true);
            dispose();
        });

        btnUsuarios.addActionListener(e -> {
            new UsuarioCrudView().setVisible(true);
            dispose();
        });

        panelBotones.add(btnLibros);
        panelBotones.add(btnPrestamos);
        panelBotones.add(btnUsuarios);

        centro.add(panelBotones);

        // 🔽 FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(new Color(240, 240, 240));
        footer.setPreferredSize(new Dimension(750, 30));

        JLabel copy = new JLabel("© 2026 Sistema de Biblioteca");
        copy.setFont(new Font("Arial", Font.PLAIN, 11));

        footer.add(copy);

        // AGREGAR TODO
        panel.add(header, BorderLayout.NORTH);
        panel.add(centro, BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        add(panel);
    }

    private Icon cargarLogoInstituto(int ancho, int alto) {
        File archivo = new File("data/vallegrande.jpg");
        if (archivo.exists()) {
            ImageIcon original = new ImageIcon(archivo.getAbsolutePath());
            Image redimensionada = original.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            return new ImageIcon(redimensionada);
        }
        return crearLogoRespaldo(ancho, alto);
    }

    private Icon crearLogoRespaldo(int ancho, int alto) {
        BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = imagen.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(255, 255, 255, 30));
        g2.fillRoundRect(0, 0, ancho - 1, alto - 1, 12, 12);
        g2.setColor(Color.WHITE);
        g2.drawRoundRect(0, 0, ancho - 1, alto - 1, 12, 12);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        FontMetrics fm = g2.getFontMetrics();
        String texto = "VG";
        int x = (ancho - fm.stringWidth(texto)) / 2;
        int y = (alto - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(texto, x, y);
        g2.dispose();
        return new ImageIcon(imagen);
    }
}