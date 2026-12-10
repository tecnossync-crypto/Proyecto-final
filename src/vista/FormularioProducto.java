package vista;

import java.awt.Color;
import java.awt.Window;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

import dao.ProductoDAO;
import modelo.Producto;

/*
 * Ventana emergente para crear o editar un producto.
 * Si producto es null se crea uno nuevo (solo boton Guardar),
 * si no, se muestran sus datos con los botones Guardar y Eliminar.
 */
public class FormularioProducto extends JDialog {

    private JTextField txtNombre;
    private JTextField txtMarca;
    private JTextField txtCategoria;
    private JTextField txtPrecio;
    private JTextField txtCantidad;

    private Producto producto;
    private boolean huboCambios = false;
    private ProductoDAO productoDAO = new ProductoDAO();

    public FormularioProducto(Window padre, Producto producto) {
        super(padre, ModalityType.APPLICATION_MODAL);
        this.producto = producto;

        setTitle(producto == null ? "Nuevo producto" : "Editar producto");
        setSize(340, 470);
        setLocationRelativeTo(padre);
        setResizable(false);

        JPanel caja = new JPanel(null);
        caja.setBackground(Estilo.AZUL_CLARO);
        caja.setBorder(new LineBorder(Color.DARK_GRAY));
        setContentPane(caja);

        JLabel titulo = Estilo.titulo(producto == null ? "Nuevo producto" : "Producto");
        titulo.setBounds(30, 12, 260, 35);
        caja.add(titulo);

        txtNombre = new JTextField();
        txtMarca = new JTextField();
        txtCategoria = new JTextField();
        txtPrecio = new JTextField();
        txtCantidad = new JTextField();

        int y = 55;
        y = agregarCampo(caja, "Nombre", txtNombre, y);
        y = agregarCampo(caja, "Marca", txtMarca, y);
        y = agregarCampo(caja, "Categoría", txtCategoria, y);
        y = agregarCampo(caja, "Precio", txtPrecio, y);
        y = agregarCampo(caja, "Cantidad Disponible", txtCantidad, y);

        JButton btnGuardar = Estilo.boton("Guardar");
        caja.add(btnGuardar);
        btnGuardar.addActionListener(e -> guardar());

        if (producto == null) {
            btnGuardar.setBounds(30, y + 10, 265, 36);
        } else {
            btnGuardar.setBounds(30, y + 10, 125, 36);

            JButton btnEliminar = Estilo.boton("Eliminar");
            btnEliminar.setBackground(Estilo.ROJO);
            btnEliminar.setBounds(170, y + 10, 125, 36);
            caja.add(btnEliminar);
            btnEliminar.addActionListener(e -> eliminar());

            cargarDatos();
        }
    }

    private int agregarCampo(JPanel panel, String texto, JTextField campo, int y) {
        JLabel lbl = Estilo.etiqueta(texto);
        lbl.setBounds(30, y, 265, 18);
        panel.add(lbl);
        campo.setBounds(30, y + 18, 265, 28);
        panel.add(campo);
        return y + 56;
    }

    private void cargarDatos() {
        txtNombre.setText(producto.getNombre());
        txtMarca.setText(producto.getMarca());
        txtCategoria.setText(producto.getCategoria());
        txtPrecio.setText(String.valueOf(producto.getPrecio()));
        txtCantidad.setText(String.valueOf(producto.getCantidad()));
    }

    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String marca = txtMarca.getText().trim();
        String categoria = txtCategoria.getText().trim();
        String precioTexto = txtPrecio.getText().trim();
        String cantidadTexto = txtCantidad.getText().trim();

        if (nombre.isEmpty() || marca.isEmpty() || categoria.isEmpty() || precioTexto.isEmpty()
                || cantidadTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int precio;
        int cantidad;
        try {
            precio = Integer.parseInt(precioTexto);
            cantidad = Integer.parseInt(cantidadTexto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El precio y la cantidad deben ser números enteros", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (precio < 0 || cantidad < 0) {
            JOptionPane.showMessageDialog(this, "El precio y la cantidad no pueden ser negativos", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean nuevo = (producto == null);
        Producto p = nuevo ? new Producto() : producto;
        p.setNombre(nombre);
        p.setMarca(marca);
        p.setCategoria(categoria);
        p.setPrecio(precio);
        p.setCantidad(cantidad);

        boolean ok = nuevo ? productoDAO.insertar(p) : productoDAO.actualizar(p);
        if (ok) {
            huboCambios = true;
            dispose();
        }
    }

    private void eliminar() {
        int r = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar " + producto.getDescripcion() + "?",
                "Eliminar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && productoDAO.eliminar(producto.getId())) {
            huboCambios = true;
            dispose();
        }
    }

    public boolean isHuboCambios() {
        return huboCambios;
    }
}
