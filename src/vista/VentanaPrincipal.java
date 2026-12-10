package vista;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import modelo.Usuario;

public class VentanaPrincipal extends JFrame {

    private Usuario usuarioActual;
    private JLabel lblBienvenida;

    public VentanaPrincipal(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;

        setTitle("Sistema de Almacén - Menú principal");
        setSize(640, 380);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel fondo = new JPanel(null);
        fondo.setBackground(Color.WHITE);
        setContentPane(fondo);

        lblBienvenida = Estilo.titulo("");
        lblBienvenida.setBounds(40, 20, 400, 35);
        fondo.add(lblBienvenida);
        actualizarBienvenida();

        JButton btnCerrarSesion = Estilo.boton("CERRAR SESIÓN");
        btnCerrarSesion.setBounds(450, 25, 150, 32);
        fondo.add(btnCerrarSesion);

        JButton btnUsuarios = botonMenu("Usuarios", new IconoUsuario(70));
        btnUsuarios.setBounds(80, 100, 190, 190);
        fondo.add(btnUsuarios);

        JButton btnProductos = botonMenu("Productos", new IconoProducto(70));
        btnProductos.setBounds(310, 100, 190, 190);
        fondo.add(btnProductos);

        btnUsuarios.addActionListener(e -> {
            setVisible(false);
            new VentanaUsuarios(this).setVisible(true);
        });

        btnProductos.addActionListener(e -> {
            setVisible(false);
            new VentanaProductos(this).setVisible(true);
        });

        btnCerrarSesion.addActionListener(e -> cerrarSesion());
    }

    // boton grande con el icono arriba y el texto abajo
    private JButton botonMenu(String texto, javax.swing.Icon icono) {
        JButton b = new JButton(texto, icono);
        b.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        b.setBackground(Estilo.AZUL_CLARO);
        b.setBorder(new LineBorder(Color.DARK_GRAY));
        b.setFocusPainted(false);
        b.setVerticalTextPosition(SwingConstants.BOTTOM);
        b.setHorizontalTextPosition(SwingConstants.CENTER);
        b.setIconTextGap(15);
        b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return b;
    }

    private void actualizarBienvenida() {
        lblBienvenida.setText("Bienvenido, " + usuarioActual.getNombre());
    }

    private void cerrarSesion() {
        int r = JOptionPane.showConfirmDialog(this, "¿Desea cerrar sesión?", "Cerrar sesión",
                JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            dispose();
            new VentanaLogin().setVisible(true);
        }
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // se llama si el usuario logueado edita sus propios datos
    public void setUsuarioActual(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
        actualizarBienvenida();
    }
}
