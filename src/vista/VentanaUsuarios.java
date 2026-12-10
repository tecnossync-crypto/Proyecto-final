package vista;

import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import dao.UsuarioDAO;
import modelo.Usuario;

public class VentanaUsuarios extends JFrame {

    private VentanaPrincipal principal;
    private JTable tabla;
    private DefaultTableModel modelo;
    private List<Usuario> listaUsuarios;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public VentanaUsuarios(VentanaPrincipal principal) {
        this.principal = principal;

        setTitle("Gestión de usuarios");
        setSize(780, 490);
        setLocationRelativeTo(null);
        setResizable(false);
        // al cerrar con la X tambien vuelve al menu principal
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                volver();
            }
        });

        JPanel fondo = new JPanel(null);
        fondo.setBackground(Color.WHITE);
        setContentPane(fondo);

        JLabel titulo = Estilo.titulo("Usuarios Registrados");
        titulo.setBounds(30, 15, 400, 40);
        fondo.add(titulo);

        String[] columnas = { "Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario" };
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        Estilo.tabla(tabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30, 65, 705, 290);
        fondo.add(scroll);

        JButton btnNuevo = Estilo.boton("NUEVO");
        JButton btnActualizar = Estilo.boton("ACTUALIZAR");
        JButton btnEliminar = Estilo.boton("ELIMINAR");
        JButton btnVolver = Estilo.boton("←  VOLVER");

        btnNuevo.setBounds(30, 380, 160, 38);
        btnActualizar.setBounds(212, 380, 160, 38);
        btnEliminar.setBounds(394, 380, 160, 38);
        btnVolver.setBounds(575, 380, 160, 38);

        fondo.add(btnNuevo);
        fondo.add(btnActualizar);
        fondo.add(btnEliminar);
        fondo.add(btnVolver);

        btnNuevo.addActionListener(e -> nuevo());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnVolver.addActionListener(e -> volver());

        cargarTabla();
    }

    // vuelve a leer los usuarios de la base de datos y llena la tabla
    private void cargarTabla() {
        modelo.setRowCount(0);
        listaUsuarios = usuarioDAO.listar();
        for (Usuario u : listaUsuarios) {
            modelo.addRow(new Object[] { u.getNombre(), u.getApellido(), u.getTelefono(), u.getEmail(),
                    u.getUserName() });
        }
    }

    private Usuario usuarioSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la lista");
            return null;
        }
        return listaUsuarios.get(fila);
    }

    private void nuevo() {
        VentanaRegistro form = new VentanaRegistro(this, null);
        form.setVisible(true);
        if (form.isGuardado()) {
            cargarTabla();
        }
    }

    private void actualizar() {
        Usuario u = usuarioSeleccionado();
        if (u == null) {
            return;
        }
        VentanaRegistro form = new VentanaRegistro(this, u);
        form.setVisible(true);
        if (form.isGuardado()) {
            if (u.getId() == principal.getUsuarioActual().getId()) {
                principal.setUsuarioActual(form.getUsuario());
            }
            cargarTabla();
        }
    }

    private void eliminar() {
        Usuario u = usuarioSeleccionado();
        if (u == null) {
            return;
        }
        if (u.getId() == principal.getUsuarioActual().getId()) {
            JOptionPane.showMessageDialog(this, "No puede eliminar el usuario con el que inició sesión");
            return;
        }
        // getDescripcion() viene de Entidad (polimorfismo)
        int r = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar " + u.getDescripcion() + "?",
                "Eliminar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && usuarioDAO.eliminar(u.getId())) {
            cargarTabla();
        }
    }

    private void volver() {
        dispose();
        principal.setVisible(true);
    }
}
