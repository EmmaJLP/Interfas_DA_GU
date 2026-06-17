import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class DashboardAdmin extends JFrame {

    // colores principales

    private final Color MENU = new Color(57, 72, 128);
    private final Color HEADER = new Color(219, 214, 207);
    private final Color CARD1 = new Color(181, 208, 230);
    private final Color CARD2 = new Color(193, 199, 225);
    private final Color CARD3 = new Color(221, 216, 210);
    private final Color CONFIG = new Color(181, 130, 181);

    public DashboardAdmin() {

        // configuracion de la ventana

        setTitle("WorkBridge");
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // menu lateral

        JPanel menu = new JPanel();
        menu.setBounds(0, 0, 270, 768);
        menu.setBackground(MENU);
        menu.setLayout(null);
        add(menu);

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

        // opciones del menu

        String[] opciones = {
                "Inicio",
                "Mi perfil",
                "Buscar Vacantes",
                "Mis postulaciones",
                "Entrevistas",
                "Notificaciones",
                "Documentos"
        };

        int y = 140;

        for (String texto : opciones) {

            JButton btn = new JButton(texto);

            btn.setBounds(15, y, 235, 38);
            btn.setBackground(MENU);
            btn.setForeground(Color.WHITE);

            btn.setBorderPainted(false);
            btn.setFocusPainted(false);

            btn.setHorizontalAlignment(SwingConstants.LEFT);

            btn.setFont(new Font(
                    "Arial Rounded MT Bold",
                    Font.PLAIN,
                    16));

            menu.add(btn);

            y += 40;
        }

        // boton configuracion

        JButton config = new JButton("⚙ Configuracion");

        config.setBounds(15, y + 5, 230, 34);
        config.setBackground(CONFIG);
        config.setForeground(Color.WHITE);

        config.setBorder(new LineBorder(
                new Color(240, 210, 240)));

        config.setFocusPainted(false);

        config.setHorizontalAlignment(
                SwingConstants.LEFT);

        config.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                16));

        menu.add(config);

        // texto del dashboard

        JLabel admin = new JLabel("Dashboard Administrado");

        admin.setBounds(50, y + 45, 180, 20);

        admin.setForeground(Color.WHITE);

        admin.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                12));

        menu.add(admin);

        // boton cerrar sesion

        JButton cerrar = new JButton("Cerrar sesion");

        cerrar.setBounds(20, y + 80, 220, 40);

        cerrar.setBackground(MENU);
        cerrar.setForeground(Color.WHITE);

        cerrar.setBorderPainted(false);
        cerrar.setFocusPainted(false);

        cerrar.setHorizontalAlignment(
                SwingConstants.LEFT);

        cerrar.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                16));

        menu.add(cerrar);

        // empresa inferior

        JLabel empresa = new JLabel("TechCorp S.A.");

        empresa.setBounds(20, 650, 200, 35);

        empresa.setForeground(Color.WHITE);

        empresa.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                16));

        menu.add(empresa);

        // barra superior

        JPanel top = new JPanel();

        top.setBounds(270, 0, 1096, 45);

        top.setBackground(HEADER);

        top.setLayout(null);

        add(top);

        // titulo

        JLabel titulo = new JLabel(
                "Dashboard administrativo");

        titulo.setBounds(10, 4, 300, 20);

        titulo.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                18));

        top.add(titulo);

        // fecha

        JLabel fecha = new JLabel(
                "Domingo, 7 de junio de 2026");

        fecha.setBounds(10, 22, 250, 15);

        fecha.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                12));

        top.add(fecha);

        // usuario

        JLabel usuario = new JLabel(
                "Administrador");

        usuario.setBounds(880, 10, 180, 20);

        usuario.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                16));

        top.add(usuario);

        // panel principal

        JPanel contenido = new JPanel();

        contenido.setBounds(270, 45, 1096, 723);

        contenido.setBackground(Color.WHITE);

        contenido.setLayout(null);

        add(contenido);

        // tarjetas superiores

        contenido.add(crearTarjeta(
                "Resumen de Usuario",
                "127",
                "Usuarios",
                CARD1,
                100,
                70));

        contenido.add(crearTarjeta(
                "Ofertas De Empleo",
                "36",
                "Activas",
                CARD2,
                420,
                70));

        contenido.add(crearTarjeta(
                "Comunicaciones",
                "25",
                "Enviadas",
                CARD3,
                740,
                70));

        // grafica usuarios

        JPanel grafica1 = new JPanel();

        grafica1.setBounds(100, 220, 290, 200);

        grafica1.setBorder(
                new LineBorder(Color.GRAY));

        grafica1.setBackground(Color.WHITE);

        grafica1.add(new JLabel("Usuarios"));

        contenido.add(grafica1);

        // grafica empleos

        JPanel grafica2 = new JPanel();

        grafica2.setBounds(470, 220, 290, 200);

        grafica2.setBorder(
                new LineBorder(Color.GRAY));

        grafica2.setBackground(Color.WHITE);

        grafica2.add(new JLabel(
                "Ofertas de Empleo"));

        contenido.add(grafica2);
    }

    // metodo para crear tarjetas

    private JPanel crearTarjeta(
            String titulo,
            String valor,
            String subtitulo,
            Color color,
            int x,
            int y) {

        JPanel panel = new JPanel();

        panel.setBounds(x, y, 240, 130);

        panel.setBackground(color);

        panel.setBorder(
                new LineBorder(Color.GRAY));

        panel.setLayout(null);

        // titulo

        JLabel t = new JLabel(titulo);

        t.setBounds(10, 10, 200, 20);

        t.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                16));

        panel.add(t);

        // numero principal

        JLabel v = new JLabel(valor);

        v.setBounds(10, 30, 140, 60);

        v.setFont(new Font(
                "Arial Rounded MT Bold",
                Font.PLAIN,
                52));

        panel.add(v);

        // subtitulo

        JLabel s = new JLabel(subtitulo);

        s.setBounds(12, 100, 100, 20);

        s.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14));

        panel.add(s);

        return panel;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new DashboardAdmin().setVisible(true);

        });
    }
}