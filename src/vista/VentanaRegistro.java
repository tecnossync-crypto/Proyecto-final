package vista;

import java.awt.Color;
import java.awt.Window;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

import dao.UsuarioDAO;
import modelo.Usuario;

/*
 * Formulario de usuario. Se usa para registrarse desde el login, para crear
 * un usuario nuevo y para actualizar uno existente desde Gestion de Usuarios.
 * Si recibe un usuario es modo "actualizar", si recibe null es modo "registro".
 */
public class VentanaRegistro extends JDialog {

    private JTextField txtUserName;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JPasswordField txtClave;
    private JPasswordField txtConfirmar;

    private Usuario usuario;
    private boolean guardado = false;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public VentanaRegistro(Window padre, Usuario usuario) {
        super(padre, ModalityType.APPLICATION_MODAL);
        this.usuario = usuario;

        setTitle(usuario == null ? "Registro de usuario" : "Actualizar usuario");
        setSize(380, 620);
        setLocationRelativeTo(padre);
        setResizable(false);

        JPanel fondo = new JPanel(null);
        fondo.setBackground(Color.WHITE);
        setContentPane(fondo);

        JPanel caja = new JPanel(null);
        caja.setBackground(Estilo.AZUL_CLARO);
        caja.setBorder(new LineBorder(Color.DARK_GRAY));
        caja.setBounds(35, 15, 295, 545);
        fondo.add(caja);

        JLabel titulo = Estilo.titulo(usuario == null ? "REGISTRO" : "ACTUALIZAR");
        titulo.setBounds(25, 12, 240, 35);
        caja.add(titulo);

        txtUserName = new JTextField();
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();
        txtClave = new JPasswordField();
        txtConfirmar = new JPasswordField();

        int y = 55;
        y = agregarCampo(caja, "Nombre de Usuario", txtUserName, y);
        y = agregarCampo(caja, "Nombre", txtNombre, y);
        y = agregarCampo(caja, "Apellido", txtApellido, y);
        y = agregarCampo(caja, "Número de teléfono", txtTelefono, y);
        y = agregarCampo(caja, "Correo electrónico", txtCorreo, y);
        y = agregarCampo(caja, "Contraseña", txtClave, y);
        y = agregarCampo(caja, "Confirmar contraseña", txtConfirmar, y);

        JButton btnGuardar = Estilo.boton(usuario == null ? "Registrar" : "Guardar cambios");
        btnGuardar.setBounds(25, y + 5, 245, 35);
        caja.add(btnGuardar);
        btnGuardar.addActionListener(e -> guardar());

        if (usuario != null) {
            cargarDatos();
        }
    }

    // agrega una etiqueta con su caja de texto y devuelve la siguiente posicion
    private int agregarCampo(JPanel panel, String texto, JTextField campo, int y) {
        JLabel lbl = Estilo.etiqueta(texto);
        lbl.setBounds(25, y, 245, 18);
        panel.add(lbl);
        campo.setBounds(25, y + 18, 245, 28);
        panel.add(campo);
        return y + 56;
    }

    private void cargarDatos() {
        txtUserName.setText(usuario.getUserName());
        txtNombre.setText(usuario.getNombre());
        txtApellido.setText(usuario.getApellido());
        txtTelefono.setText(usuario.getTelefono());
        txtCorreo.setText(usuario.getEmail());
        txtClave.setText(usuario.getPassword());
        txtConfirmar.setText(usuario.getPassword());
    }

    private String texto(JTextField campo) {
        if (campo instanceof JPasswordField) {
            return new String(((JPasswordField) campo).getPassword());
        }
        return campo.getText().trim();
    }

    private void guardar() {
        JTextField[] campos = { txtUserName, txtNombre, txtApellido, txtTelefono, txtCorreo, txtClave, txtConfirmar };
        String[] nombres = { "Nombre de usuario", "Nombre", "Apellido", "Número de teléfono", "Correo electrónico",
                "Contraseña", "Confirmar contraseña" };

        // todos los campos son obligatorios, se avisa cual falta
        for (int i = 0; i < campos.length; i++) {
            if (texto(campos[i]).isEmpty()) {
                JOptionPane.showMessageDialog(this, "Falta llenar el campo: " + nombres[i], "Campo obligatorio",
                        JOptionPane.WARNING_MESSAGE);
                campos[i].requestFocus();
                return;
            }
        }

        if (!texto(txtClave).equals(texto(txtConfirmar))) {
            JOptionPane.showMessageDialog(this, "La contraseña y la confirmación no coinciden", "Error",
                    JOptionPane.ERROR_MESSAGE);
            txtConfirmar.setText("");
            txtConfirmar.requestFocus();
            return;
        }

        int idActual = (usuario == null) ? 0 : usuario.getId();
        if (usuarioDAO.existeUserName(texto(txtUserName), idActual)) {
            JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya existe, elija otro", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean nuevo = (usuario == null);
        if (nuevo) {
            usuario = new Usuario();
        }
        usuario.setUserName(texto(txtUserName));
        usuario.setNombre(texto(txtNombre));
        usuario.setApellido(texto(txtApellido));
        usuario.setTelefono(texto(txtTelefono));
        usuario.setEmail(texto(txtCorreo));
        usuario.setPassword(texto(txtClave));

        boolean ok = nuevo ? usuarioDAO.insertar(usuario) : usuarioDAO.actualizar(usuario);
        if (ok) {
            JOptionPane.showMessageDialog(this, nuevo ? "Usuario registrado correctamente" : "Usuario actualizado");
            guardado = true;
            dispose();
        } else if (nuevo) {
            usuario = null;
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
