package vallegrande.edu.pe.view;



import vallegrande.edu.pe.controller.LibroController;
import vallegrande.edu.pe.model.Libro;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.regex.Pattern;

public class LibroCrudView extends JFrame {

    private static final Color COLOR_PRIMARIO = new Color(21, 67, 96);
    private static final Color COLOR_FONDO = new Color(245, 247, 250);
    private static final Color COLOR_TARJETA = Color.WHITE;
    private static final Color COLOR_TEXTO = new Color(44, 62, 80);
    private static final Color COLOR_AGREGAR = new Color(39, 174, 96);
    private static final Color COLOR_EDITAR = new Color(52, 152, 219);
    private static final Color COLOR_ELIMINAR = new Color(192, 57, 43);
    private static final Color COLOR_VOLVER = new Color(108, 117, 125);

    private LibroController controller = new LibroController();
    private JTable tabla;
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField txtTitulo, txtAutor, txtCategoria, txtEstado;
    private JTextField txtBusqueda;
    private JComboBox<String> cmbFiltro;

    public LibroCrudView() {
        setTitle("Sistema de Biblioteca | Gestión de Libros");
        setSize(860, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(COLOR_FONDO);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARIO);
        header.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel titulo = new JLabel("📚 Gestión de Libros");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        JLabel subtitulo = new JLabel("Administra el catálogo de forma rápida y ordenada");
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

        txtTitulo = new JTextField();
        txtAutor = new JTextField();
        txtCategoria = new JTextField();
        txtEstado = new JTextField();

        estilizarCampo(txtTitulo);
        estilizarCampo(txtAutor);
        estilizarCampo(txtCategoria);
        estilizarCampo(txtEstado);

        agregarCampo(form, gbc, 0, "Título", txtTitulo);
        agregarCampo(form, gbc, 1, "Autor", txtAutor);
        gbc.gridy = 1;
        agregarCampo(form, gbc, 0, "Categoría", txtCategoria);
        agregarCampo(form, gbc, 1, "Estado", txtEstado);

        JPanel superior = new JPanel();
        superior.setLayout(new BoxLayout(superior, BoxLayout.Y_AXIS));
        superior.setOpaque(false);
        superior.add(form);
        superior.add(Box.createVerticalStrut(10));

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelBusqueda.setBackground(COLOR_FONDO);

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBuscar.setForeground(COLOR_TEXTO);

        txtBusqueda = new JTextField();
        txtBusqueda.setPreferredSize(new Dimension(260, 30));
        estilizarCampo(txtBusqueda);

        cmbFiltro = new JComboBox<>(new String[]{"Título", "Autor"});
        cmbFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbFiltro.setPreferredSize(new Dimension(120, 30));

        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(txtBusqueda);
        panelBusqueda.add(cmbFiltro);
        superior.add(panelBusqueda);

        contenedor.add(superior, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"Título", "Autor", "Categoría", "Estado"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        tabla.getTableHeader().setBackground(new Color(227, 234, 240));
        tabla.getTableHeader().setForeground(COLOR_TEXTO);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(new Color(214, 234, 248));
        sorter = new TableRowSorter<>(modelo);
        tabla.setRowSorter(sorter);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(218, 225, 231)));
        contenedor.add(scrollTabla, BorderLayout.CENTER);

        add(contenedor, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
        botones.setBackground(COLOR_FONDO);
        botones.setBorder(new EmptyBorder(0, 16, 6, 16));

        JButton btnVolver = new JButton("Menú");
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        estilizarBoton(btnVolver, COLOR_VOLVER, "\u2B05");
        estilizarBoton(btnAgregar, COLOR_AGREGAR, "\u2795");
        estilizarBoton(btnEditar, COLOR_EDITAR, "\u270F");
        estilizarBoton(btnEliminar, COLOR_ELIMINAR, "\uD83D\uDDD1");

        botones.add(btnVolver);
        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnEliminar);

        add(botones, BorderLayout.SOUTH);

        // EVENTOS

        btnVolver.addActionListener(e -> {
            new MiniPaginaView().setVisible(true);
            dispose();
        });

        btnAgregar.addActionListener(e -> {
            if (validar()) {
                controller.agregar(
                        txtTitulo.getText(),
                        txtAutor.getText(),
                        txtCategoria.getText(),
                        txtEstado.getText()
                );
                limpiar();
                cargarTabla();
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                int filaModelo = tabla.convertRowIndexToModel(fila);
                controller.eliminar(filaModelo);
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un registro");
            }
        });

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();

            if (fila >= 0) {
                int filaModelo = tabla.convertRowIndexToModel(fila);
                Libro l = controller.listar().get(filaModelo);

                String t = JOptionPane.showInputDialog("Título:", l.getTitulo());
                String a = JOptionPane.showInputDialog("Autor:", l.getAutor());
                String c = JOptionPane.showInputDialog("Categoría:", l.getCategoria());
                String es = JOptionPane.showInputDialog("Estado:", l.getEstado());

                if (t == null || a == null || c == null || es == null) {
                    return;
                }

                if (t.isEmpty() || a.isEmpty() || c.isEmpty() || es.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Campos vacíos no permitidos");
                    return;
                }

                controller.editar(filaModelo, t, a, c, es);
                cargarTabla();

            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un registro");
            }
        });

        txtBusqueda.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                aplicarFiltro();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                aplicarFiltro();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                aplicarFiltro();
            }
        });

        cmbFiltro.addActionListener(e -> aplicarFiltro());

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
        if (txtTitulo.getText().isEmpty() ||
                txtAutor.getText().isEmpty() ||
                txtCategoria.getText().isEmpty() ||
                txtEstado.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return false;
        }
        return true;
    }

    private void limpiar() {
        txtTitulo.setText("");
        txtAutor.setText("");
        txtCategoria.setText("");
        txtEstado.setText("");
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Libro l : controller.listar()) {
            modelo.addRow(new Object[]{
                    l.getTitulo(),
                    l.getAutor(),
                    l.getCategoria(),
                    l.getEstado()
            });
        }
        aplicarFiltro();
    }

    private void aplicarFiltro() {
        if (sorter == null) {
            return;
        }

        String texto = txtBusqueda == null ? "" : txtBusqueda.getText().trim();
        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
            return;
        }

        int columna = cmbFiltro != null && "Autor".equals(cmbFiltro.getSelectedItem()) ? 1 : 0;
        String patron = "(?i)" + Pattern.quote(texto);
        sorter.setRowFilter(RowFilter.regexFilter(patron, columna));
    }
}