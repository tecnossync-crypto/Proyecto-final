package vista;

import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

import dao.UsuarioDAO;
import modelo.Usuario;

// HERENCIA: todas las ventanas heredan de JFrame (o JDialog) de Swing
public class VentanaLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public VentanaLogin() {
        setTitle("Sistema de Almacén - Login");
        setSize(460, 440);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel fondo = new JPanel(null);
        fondo.setBackground(Color.WHITE);
        setContentPane(fondo);

        JPanel caja = new JPanel(null);
        caja.setBackground(Estilo.AZUL_CLARO);
        caja.setBorder(new LineBorder(Color.DARK_GRAY));
        caja.setBounds(80, 30, 290, 330);
        fondo.add(caja);

        JLabel titulo = Estilo.titulo("LOGIN");
        titulo.setBounds(25, 20, 200, 35);
        caja.add(titulo);

        JLabel lblUsuario = Estilo.etiqueta("Nombre de Usuario");
        lblUsuario.setBounds(25, 75, 240, 20);
        caja.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(25, 95, 240, 30);
        caja.add(txtUsuario);

        JLabel lblClave = Estilo.etiqueta("Contraseña");
        lblClave.setBounds(25, 135, 240, 20);
        caja.add(lblClave);

        // JPasswordField oculta lo que se escribe
        txtClave = new JPasswordField();
        txtClave.setBounds(25, 155, 240, 30);
        caja.add(txtClave);

        JButton btnEntrar = Estilo.boton("Entrar");
        btnEntrar.setBounds(25, 205, 240, 35);
        caja.add(btnEntrar);

        JButton btnRegistrarse = new JButton("¿No tienes cuenta? Registrarse");
        btnRegistrarse.setBounds(25, 255, 240, 25);
        btnRegistrarse.setFont(Estilo.TEXTO);
        btnRegistrarse.setForeground(Estilo.AZUL_OSCURO);
        btnRegistrarse.setContentAreaFilled(false);
        btnRegistrarse.setBorderPainted(false);
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.setCursor(new Cursor(Cursor.HAND_CURSOR));
        caja.add(btnRegistrarse);

        btnEntrar.addActionListener(e -> iniciarSesion());
        btnRegistrarse.addActionListener(e -> abrirRegistro());

        // con Enter tambien se inicia sesion
        getRootPane().setDefaultButton(btnEntrar);
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());

        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar su usuario y contraseña, si no está registrado debe registrarse", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario u = usuarioDAO.login(usuario, clave);
        if (u == null) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // se cierra el login y se abre la pantalla principal
        dispose();
        new VentanaPrincipal(u).setVisible(true);
    }

    private void abrirRegistro() {
        VentanaRegistro registro = new VentanaRegistro(this, null);
        registro.setVisible(true);
    }
}
