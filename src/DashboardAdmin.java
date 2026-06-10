import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardAdmin extends javax.swing.JFrame {
    // Paleta de colores
    private final Color COLOR_FONDO = Color.decode("#D4CDC5");
    private final Color COLOR_SECUNDARIO = Color.decode("#5B88A5");
    private final Color COLOR_MENU = Color.decode("#243A69");
    private final Color COLOR_ACENTO = Color.decode("#9B73A6");
 
    public DashboardAdmin() {
        setTitle("Work Bridge - Dashboard Administrativo");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //-----------------------------
        // PANEL LATERAL
        //-----------------------------
        JPanel menuLateral = new JPanel();
        menuLateral.setPreferredSize(new Dimension(300, 1080));
        menuLateral.setBackground(COLOR_MENU);
        menuLateral.setLayout(null);

        // Logo
        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(20, 20, 250, 120);
        menuLateral.add(lblLogo);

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
            btn.setBounds(20, y, 240, 40);
            btn.setBackground(COLOR_MENU);
            btn.setForeground(Color.WHITE);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            menuLateral.add(btn);
            y += 50;
        }

        JButton btnConfig = new JButton("Configuración");
        btnConfig.setBounds(20, y + 10, 240, 40);
        btnConfig.setBackground(COLOR_ACENTO);
        btnConfig.setForeground(Color.WHITE);
        btnConfig.setFocusPainted(false);
        menuLateral.add(btnConfig);

        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.setBounds(20, y + 70, 240, 40);
        btnCerrar.setBackground(COLOR_MENU);
        btnCerrar.setForeground(Color.WHITE);
        menuLateral.add(btnCerrar);

        add(menuLateral, BorderLayout.WEST);

        //-----------------------------
        // CONTENIDO PRINCIPAL
        //-----------------------------
        JPanel contenido = new JPanel();
        contenido.setBackground(Color.WHITE);
        contenido.setLayout(null);

        JLabel titulo = new JLabel("Dashboard Administrativo");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setBounds(40, 20, 500, 40);
        contenido.add(titulo);

        //-----------------------------
        // TARJETAS
        //-----------------------------
        JPanel cardUsuarios = crearTarjeta("Usuarios", "127", COLOR_SECUNDARIO);
        cardUsuarios.setBounds(50, 100, 300, 150);

        JPanel cardVacantes = crearTarjeta("Vacantes Activas", "36", COLOR_FONDO);
        cardVacantes.setBounds(400, 100, 300, 150);

        JPanel cardComunicaciones = crearTarjeta("Comunicaciones", "25", COLOR_FONDO);
        cardComunicaciones.setBounds(750, 100, 300, 150);

        contenido.add(cardUsuarios);
        contenido.add(cardVacantes);
        contenido.add(cardComunicaciones);

        //-----------------------------
        // GRÁFICAS (PLACEHOLDER)
        //-----------------------------
        JPanel graficaUsuarios = new JPanel();
        graficaUsuarios.setBounds(50, 320, 500, 300);
        graficaUsuarios.setBorder(BorderFactory.createTitledBorder("Usuarios"));
        graficaUsuarios.setBackground(Color.WHITE);

        JPanel graficaVacantes = new JPanel();
        graficaVacantes.setBounds(620, 320, 500, 300);
        graficaVacantes.setBorder(BorderFactory.createTitledBorder("Ofertas de Empleo"));
        graficaVacantes.setBackground(Color.WHITE);

        contenido.add(graficaUsuarios);
        contenido.add(graficaVacantes);

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearTarjeta(String titulo, String valor, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(color);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 50));

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(lblValor, BorderLayout.CENTER);

        return panel;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>                        

 
     public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
          
        SwingUtilities.invokeLater(() -> {
            DashboardAdmin ventana = new DashboardAdmin();
            ventana.setVisible(true);
        });
    }
}
    
