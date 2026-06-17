import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GestionUsuarios extends JFrame {

    // COLORES
    private final Color AZUL_MENU = new Color(58, 73, 129);
    private final Color MORADO = new Color(196, 167, 206);
    private final Color BEIGE = new Color(219, 213, 205);
    private final Color GRIS_FILAS = new Color(245, 245, 245);

    public GestionUsuarios() {

        setTitle("Gestión de Usuarios");
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        crearMenuLateral();
        crearContenidoPrincipal();

        setVisible(true);
    }

    private void crearMenuLateral() {

        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBounds(0, 0, 260, 768);
        menu.setBackground(AZUL_MENU);

        // logo
        ImageIcon iconoOriginal = new ImageIcon(
                getClass().getResource("/imagen/logo2 (2)-Photoroom.png")
        );

        Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                220,
                120,
                Image.SCALE_SMOOTH
        );

        ImageIcon logoEscalado = new ImageIcon(imagenEscalada);

        JLabel logo = new JLabel(logoEscalado);

        logo.setBounds(20, 10, 220, 120);

        menu.add(logo);

        String[] opciones = {
                "Inicio",
                "Mi perfil",
                "Buscar Vacantes",
                "Mis postulaciones",
                "Entrevistas",
                "Notificaciones",
                "Documentos"
        };

        int y = 180;

        for (String opcion : opciones) {

            JButton btn = new JButton(opcion);

            btn.setBounds(15, y, 220, 40);
            btn.setBackground(AZUL_MENU);
            btn.setForeground(Color.WHITE);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));

            menu.add(btn);

            y += 40;
        }

        JButton configuracion = new JButton("⚙ Configuración");

        configuracion.setBounds(15, y + 10, 230, 35);
        configuracion.setBackground(MORADO);
        configuracion.setForeground(Color.WHITE);
        configuracion.setFocusPainted(false);
        configuracion.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        menu.add(configuracion);

        JLabel submenu = new JLabel("Gestión de Usuarios");

        submenu.setBounds(50, y + 55, 180, 25);
        submenu.setForeground(Color.WHITE);
        submenu.setFont(new Font("Segoe UI", Font.BOLD, 14));

        menu.add(submenu);

        JButton cerrarSesion = new JButton("Cerrar sesión");

        cerrarSesion.setBounds(25, 600, 180, 35);
        cerrarSesion.setBackground(AZUL_MENU);
        cerrarSesion.setForeground(Color.WHITE);
        cerrarSesion.setBorderPainted(false);
        cerrarSesion.setFocusPainted(false);
        cerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 16));

        menu.add(cerrarSesion);

        JLabel empresa = new JLabel("TechCorp S.A.");

        empresa.setBounds(20, 690, 180, 30);
        empresa.setForeground(Color.WHITE);
        empresa.setFont(new Font("Segoe UI", Font.BOLD, 18));

        menu.add(empresa);

        add(menu);
    }

    private void crearContenidoPrincipal() {

        JPanel principal = new JPanel();
        principal.setLayout(null);
        principal.setBounds(260, 0, 1106, 768);
        principal.setBackground(Color.WHITE);

        // ==========================
        // BARRA SUPERIOR
        // ==========================

        JPanel superior = new JPanel();
        superior.setLayout(null);
        superior.setBounds(0, 0, 1106, 70);
        superior.setBackground(BEIGE);

        JLabel titulo = new JLabel("Gestión de Usuarios");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setBounds(15, 8, 300, 25);

        superior.add(titulo);

        JLabel fecha = new JLabel("Domingo, 7 de junio de 2026");

        fecha.setBounds(15, 35, 250, 20);
        fecha.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        superior.add(fecha);

        JButton usuarios = new JButton("Usuarios");

        usuarios.setBounds(770, 15, 170, 30);
        usuarios.setBackground(Color.WHITE);
        usuarios.setFocusPainted(false);

        superior.add(usuarios);

        JLabel campana = new JLabel("🔔");
        campana.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        campana.setBounds(960, 18, 30, 30);

        superior.add(campana);

        JLabel perfil = new JLabel("👤");
        perfil.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        perfil.setBounds(995, 18, 30, 30);

        superior.add(perfil);

        principal.add(superior);

        // ==========================
        // FILTROS
        // ==========================

        JLabel lblRol = new JLabel("Filtrar por Rol   ");

        lblRol.setBounds(20, 100, 120, 30);
        lblRol.setFont(new Font("Segoe UI", Font.BOLD, 14));

        principal.add(lblRol);

        JComboBox<String> comboRol = new JComboBox<>();

        comboRol.addItem("Rol");
        comboRol.addItem("Administrador");
        comboRol.addItem("Empresa");
        comboRol.addItem("Empleado");

        comboRol.setBounds(120, 100, 70, 30);

        principal.add(comboRol);

        JLabel lblEstado = new JLabel("Filtrar por");

        lblEstado.setBounds(220, 100, 90, 30);
        lblEstado.setFont(new Font("Segoe UI", Font.BOLD, 16));

        principal.add(lblEstado);

        JComboBox<String> comboEstado = new JComboBox<>();

        comboEstado.addItem("Estado");
        comboEstado.addItem("Activo");
        comboEstado.addItem("Inactivo");

        comboEstado.setBounds(310, 100, 90, 30);

        principal.add(comboEstado);

        JButton nuevoUsuario = new JButton("Nuevo Usuario");

        nuevoUsuario.setBounds(850, 100, 120, 30);
        nuevoUsuario.setBackground(Color.WHITE);

        principal.add(nuevoUsuario);

        // ==========================
        // PANEL TABLA
        // ==========================

        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(null);
        panelTabla.setBounds(15, 150, 950, 500);

        // ENCABEZADO MORADO

        JPanel encabezado = new JPanel();
        encabezado.setLayout(null);
        encabezado.setBounds(0, 0, 950, 35);
        encabezado.setBackground(MORADO);

        JLabel lista = new JLabel("Lista de Usuarios");

        lista.setForeground(Color.WHITE);
        lista.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lista.setBounds(15, 5, 200, 25);

        encabezado.add(lista);

        JTextField buscar = new JTextField();

        buscar.setBounds(740, 5, 200, 25);

        encabezado.add(buscar);

        panelTabla.add(encabezado);

        // ==========================
        // TABLA
        // ==========================

        String[] columnas = {
                "Nombre",
                "Correo",
                "Rol",
                "Último Acceso",
                "Estado"
        };

        DefaultTableModel modelo =
                new DefaultTableModel(columnas, 0);

        modelo.addRow(new Object[]{
                "Steven Josué",
                "nombre@gmail.com",
                "Empleado",
                "12/09/2025",
                "Activo"
        });

        modelo.addRow(new Object[]{
                "Edder Josué",
                "nombre@gmail.com",
                "Empleado",
                "07/03/2020",
                "Inactivo"
        });

        modelo.addRow(new Object[]{
                "Brenda Judith",
                "nombre@gmail.com",
                "Empleado",
                "04/04/2025",
                "Activo"
        });

        modelo.addRow(new Object[]{
                "Ana Patricia",
                "nombre@gmail.com",
                "Empleado",
                "04/06/2025",
                "Activo"
        });

        for (int i = 5; i <= 20; i++) {

            modelo.addRow(new Object[]{
                    "Usuario " + i,
                    "nombre@gmail.com",
                    "Empleado",
                    "10/06/2025",
                    i % 2 == 0 ? "Activo" : "Inactivo"
            });
        }

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(28);

        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        tabla.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13));

        tabla.getTableHeader().setBackground(
                new Color(220, 220, 220));

        tabla.setDefaultRenderer(Object.class,
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table,
                            Object value,
                            boolean isSelected,
                            boolean hasFocus,
                            int row,
                            int column) {

                        Component c =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column);

                        if (!isSelected) {

                            if (row % 2 == 0) {
                                c.setBackground(Color.WHITE);
                            } else {
                                c.setBackground(GRIS_FILAS);
                            }
                        }

                        return c;
                    }
                });

        JScrollPane scroll = new JScrollPane(tabla);

        scroll.setBounds(0, 35, 950, 465);

        panelTabla.add(scroll);

        principal.add(panelTabla);

        add(principal);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new GestionUsuarios());
    }
}