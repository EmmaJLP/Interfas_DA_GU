import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GestionUsuarios extends JFrame {

    public GestionUsuarios() {

        // COLORES
        Color BEIGE = Color.decode("#D4CDC5");
        Color AZUL_CLARO = Color.decode("#5B88A5");
        Color AZUL_OSCURO = Color.decode("#243A69");
        Color MORADO = Color.decode("#9B73A6");

        setTitle("Gestión de Usuarios");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // ==========================
        // MENU IZQUIERDO
        // ==========================
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBounds(0, 0, 350, 1080);
        menu.setBackground(AZUL_OSCURO);

        JLabel logo = new JLabel();

        // INSERTA TU LOGO AQUÍ
        // logo.setIcon(new ImageIcon(""));

        logo.setBounds(25, 20, 300, 130);
        menu.add(logo);

        String[] botones = {
                "Inicio",
                "Mi perfil",
                "Buscar Vacantes",
                "Mis postulaciones",
                "Entrevistas",
                "Notificaciones",
                "Documentos"
        };

        int y = 180;

        for (String texto : botones) {

            JButton btn = new JButton(texto);
            btn.setBounds(20, y, 280, 40);

            btn.setBackground(AZUL_OSCURO);
            btn.setForeground(Color.WHITE);

            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 20));

            menu.add(btn);

            y += 50;
        }

        JButton configuracion = new JButton("Configuración");
        configuracion.setBounds(20, y + 10, 280, 40);
        configuracion.setBackground(MORADO);
        configuracion.setForeground(Color.WHITE);
        configuracion.setBorderPainted(false);
        configuracion.setFocusPainted(false);
        configuracion.setFont(new Font("Segoe UI", Font.BOLD, 18));

        menu.add(configuracion);

        JLabel gestion = new JLabel("Gestión de Usuarios");
        gestion.setForeground(Color.WHITE);
        gestion.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gestion.setBounds(60, y + 60, 250, 30);

        menu.add(gestion);

        JButton cerrar = new JButton("Cerrar sesión");
        cerrar.setBounds(50, 800, 220, 40);
        cerrar.setBackground(AZUL_OSCURO);
        cerrar.setForeground(Color.WHITE);
        cerrar.setBorderPainted(false);

        menu.add(cerrar);

        add(menu);

        // ==========================
        // CONTENIDO PRINCIPAL
        // ==========================

        JPanel principal = new JPanel();
        principal.setLayout(null);
        principal.setBounds(350, 0, 1570, 1080);
        principal.setBackground(Color.WHITE);

        // Barra superior
        JPanel superior = new JPanel();
        superior.setLayout(null);
        superior.setBounds(0, 0, 1570, 70);
        superior.setBackground(BEIGE);

        JLabel titulo = new JLabel("Gestión de Usuarios");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setBounds(30, 20, 300, 30);

        superior.add(titulo);

        JButton usuario = new JButton("Usuario");
        usuario.setBounds(1300, 15, 180, 35);

        superior.add(usuario);

        principal.add(superior);

        // ==========================
        // FILTROS
        // ==========================

        JLabel lblRol = new JLabel("Filtrar por Rol");
        lblRol.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblRol.setBounds(50, 120, 120, 30);

        principal.add(lblRol);

        JComboBox<String> rol = new JComboBox<>();
        rol.addItem("Todos");
        rol.addItem("Administrador");
        rol.addItem("Empresa");
        rol.addItem("Usuario");

        rol.setBounds(180, 120, 180, 35);

        principal.add(rol);

        JLabel lblEstado = new JLabel("Filtrar por Estado");
        lblEstado.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblEstado.setBounds(450, 120, 140, 30);

        principal.add(lblEstado);

        JComboBox<String> estado = new JComboBox<>();
        estado.addItem("Todos");
        estado.addItem("Activo");
        estado.addItem("Inactivo");

        estado.setBounds(600, 120, 180, 35);

        principal.add(estado);

        JButton nuevoUsuario = new JButton("Nuevo Usuario");
        nuevoUsuario.setBounds(1250, 115, 200, 40);
        nuevoUsuario.setBackground(AZUL_CLARO);
        nuevoUsuario.setForeground(Color.WHITE);

        principal.add(nuevoUsuario);

        // ==========================
        // PANEL TABLA
        // ==========================

        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(null);
        panelTabla.setBounds(50, 190, 1400, 700);

        // Encabezado morado
        JPanel encabezado = new JPanel();
        encabezado.setLayout(null);
        encabezado.setBounds(0, 0, 1400, 50);
        encabezado.setBackground(MORADO);

        JLabel lista = new JLabel("Lista de Usuarios");
        lista.setForeground(Color.WHITE);
        lista.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lista.setBounds(20, 10, 200, 25);

        encabezado.add(lista);

        JTextField buscar = new JTextField();
        buscar.setBounds(1120, 10, 250, 30);

        encabezado.add(buscar);

        panelTabla.add(encabezado);

        // TABLA
        String[] columnas = {
                "Nombre",
                "Correo",
                "Rol",
                "Último Acceso",
                "Estado"
        };

        DefaultTableModel modelo =
                new DefaultTableModel(columnas, 0);

        for (int i = 1; i <= 20; i++) {

            modelo.addRow(new Object[]{
                    "Usuario " + i,
                    "usuario" + i + "@gmail.com",
                    "Empleado",
                    "12/06/2026",
                    "Activo"
            });
        }

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(35);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.setBounds(0, 50, 1400, 650);

        panelTabla.add(scroll);

        principal.add(panelTabla);

        add(principal);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GestionUsuarios();
        });
    }
}