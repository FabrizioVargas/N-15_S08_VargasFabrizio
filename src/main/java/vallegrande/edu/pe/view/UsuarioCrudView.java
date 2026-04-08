package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.UsuarioController;
import vallegrande.edu.pe.model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;

public class UsuarioCrudView extends JFrame {

    private static final Color COLOR_PRIMARIO = new Color(21, 67, 96);
    private static final Color COLOR_FONDO = new Color(245, 247, 250);
    private static final Color COLOR_TARJETA = Color.WHITE;
    private static final Color COLOR_TEXTO = new Color(44, 62, 80);
    private static final Color COLOR_AGREGAR = new Color(39, 174, 96);
    private static final Color COLOR_EDITAR = new Color(52, 152, 219);
    private static final Color COLOR_ELIMINAR = new Color(192, 57, 43);
    private static final Color COLOR_VOLVER = new Color(108, 117, 125);

    private final UsuarioController controller = new UsuarioController();
    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JTextField txtTelefono;

    public UsuarioCrudView() {
        setTitle("Sistema de Biblioteca | Gestion de Usuarios");
        setSize(860, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(COLOR_FONDO);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARIO);
        header.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel titulo = new JLabel("Gestion de Usuarios");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        JLabel subtitulo = new JLabel("Administra altas, cambios y bajas de usuarios");
        subtitulo.setForeground(new Color(220, 230, 241));
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel headerText = new JPanel();
        headerText.setOpaque(false);
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));
        headerText.add(titulo);
        headerText.add(Box.createVerticalStrut(4));
        headerText.add(subtitulo);

        header.add(headerText, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel contenedor = new JPanel(new BorderLayout(0, 14));
        contenedor.setBackground(COLOR_FONDO);
        contenedor.setBorder(new EmptyBorder(16, 22, 18, 22));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(COLOR_TARJETA);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 225, 231)),
                new EmptyBorder(14, 16, 14, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 6, 7, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        txtNombre = new JTextField();
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();

        estilizarCampo(txtNombre);
        estilizarCampo(txtCorreo);
        estilizarCampo(txtTelefono);

        agregarCampo(form, gbc, 0, "Nombre", txtNombre);
        agregarCampo(form, gbc, 1, "Correo", txtCorreo);
        agregarCampo(form, gbc, 2, "Telefono", txtTelefono);

        contenedor.add(form, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"Nombre", "Correo", "Telefono"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        tabla.getTableHeader().setBackground(new Color(227, 234, 240));
        tabla.getTableHeader().setForeground(COLOR_TEXTO);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(new Color(214, 234, 248));

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(218, 225, 231)));
        contenedor.add(scrollTabla, BorderLayout.CENTER);

        add(contenedor, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
        botones.setBackground(COLOR_FONDO);
        botones.setBorder(new EmptyBorder(0, 16, 6, 16));

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnVolver = new JButton("Menu");

        estilizarBoton(btnAgregar, COLOR_AGREGAR, "\u2795");
        estilizarBoton(btnEditar, COLOR_EDITAR, "\u270F");
        estilizarBoton(btnEliminar, COLOR_ELIMINAR, "\uD83D\uDDD1");
        estilizarBoton(btnVolver, COLOR_VOLVER, "\u2B05");

        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        botones.add(btnVolver);

        add(botones, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> {
            new MiniPaginaView().setVisible(true);
            dispose();
        });

        btnAgregar.addActionListener(e -> {
            if (validar()) {
                controller.agregar(
                        txtNombre.getText(),
                        txtCorreo.getText(),
                        txtTelefono.getText()
                );
                limpiar();
                cargarTabla();
            }
        });

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();

            if (fila >= 0) {
                Usuario u = controller.listar().get(fila);

                String nombre = JOptionPane.showInputDialog("Nombre:", u.getNombre());
                String correo = JOptionPane.showInputDialog("Correo:", u.getCorreo());
                String telefono = JOptionPane.showInputDialog("Telefono:", u.getTelefono());

                if (nombre == null || correo == null || telefono == null) {
                    return;
                }

                if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Campos vacios no permitidos");
                    return;
                }

                controller.editar(fila, nombre, correo, telefono);
                cargarTabla();

            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un registro");
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                controller.eliminar(fila);
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un registro");
            }
        });

        cargarTabla();
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int columna, String etiqueta, JTextField campo) {
        JLabel label = new JLabel(etiqueta + ":");
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(COLOR_TEXTO);

        gbc.gridx = columna * 2;
        gbc.weightx = 0;
        panel.add(label, gbc);

        gbc.gridx = columna * 2 + 1;
        gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 223)),
                new EmptyBorder(6, 8, 6, 8)
        ));
    }

    private void estilizarBoton(JButton boton, Color color, String icono) {
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setHorizontalAlignment(SwingConstants.CENTER);
        boton.setIcon(crearIconoTexto(icono));
        boton.setIconTextGap(8);
        boton.setHorizontalTextPosition(SwingConstants.RIGHT);
        boton.setPreferredSize(new Dimension(130, 34));
        boton.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
    }

    private Icon crearIconoTexto(String simbolo) {
        BufferedImage imagen = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = imagen.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        FontMetrics fm = g2.getFontMetrics();
        int x = (18 - fm.stringWidth(simbolo)) / 2;
        int y = (18 - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(simbolo, Math.max(0, x), y);
        g2.dispose();
        return new ImageIcon(imagen);
    }

    private boolean validar() {
        if (txtNombre.getText().isEmpty() ||
                txtCorreo.getText().isEmpty() ||
                txtTelefono.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return false;
        }
        return true;
    }

    private void limpiar() {
        txtNombre.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Usuario u : controller.listar()) {
            modelo.addRow(new Object[]{
                    u.getNombre(),
                    u.getCorreo(),
                    u.getTelefono()
            });
        }
    }
}
