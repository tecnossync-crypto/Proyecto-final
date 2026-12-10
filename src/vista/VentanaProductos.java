package vista;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import dao.ProductoDAO;
import modelo.Producto;

public class VentanaProductos extends JFrame {

    private VentanaPrincipal principal;
    private JTable tabla;
    private DefaultTableModel modelo;
    private List<Producto> listaProductos;
    private ProductoDAO productoDAO = new ProductoDAO();

    public VentanaProductos(VentanaPrincipal principal) {
        this.principal = principal;

        setTitle("Gestión de productos");
        setSize(780, 490);
        setLocationRelativeTo(null);
        setResizable(false);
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

        JLabel titulo = Estilo.titulo("Productos de Almacén");
        titulo.setBounds(30, 15, 400, 40);
        fondo.add(titulo);

        JLabel ayuda = Estilo.etiqueta("Haga clic en un producto para editarlo o eliminarlo");
        ayuda.setForeground(Color.GRAY);
        ayuda.setBounds(400, 25, 340, 25);
        fondo.add(ayuda);

        String[] columnas = { "Nombre", "Marca", "Categoría", "Precio", "Cantidad Disponible" };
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
        JButton btnVolver = Estilo.boton("←  VOLVER");
        btnNuevo.setBounds(30, 380, 160, 38);
        btnVolver.setBounds(212, 380, 160, 38);
        fondo.add(btnNuevo);
        fondo.add(btnVolver);

        btnNuevo.addActionListener(e -> abrirFormulario(null));
        btnVolver.addActionListener(e -> volver());

        // al hacer clic en una fila se abre el formulario con ese producto
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.rowAtPoint(e.getPoint());
                if (fila != -1) {
                    abrirFormulario(listaProductos.get(fila));
                }
            }
        });

        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        listaProductos = productoDAO.listar();
        for (Producto p : listaProductos) {
            modelo.addRow(new Object[] { p.getNombre(), p.getMarca(), p.getCategoria(), "$" + p.getPrecio(),
                    p.getCantidad() });
        }
    }

    private void abrirFormulario(Producto producto) {
        FormularioProducto form = new FormularioProducto(this, producto);
        form.setVisible(true);
        // como el formulario es modal, esta linea se ejecuta cuando se cierra
        if (form.isHuboCambios()) {
            cargarTabla();
        }
    }

    private void volver() {
        dispose();
        principal.setVisible(true);
    }
}
