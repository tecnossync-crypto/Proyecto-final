package vista;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.JTableHeader;

// Colores y metodos para que todas las ventanas se vean iguales
public class Estilo {

    public static final Color AZUL_CLARO = new Color(184, 199, 230);
    public static final Color AZUL_OSCURO = new Color(47, 84, 150);
    public static final Color AZUL_TABLA = new Color(68, 114, 196);
    public static final Color FILA_ALTERNA = new Color(217, 225, 242);
    public static final Color ROJO = new Color(192, 57, 43);

    public static final Font TITULO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font TEXTO = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 13);

    public static JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(AZUL_OSCURO);
        b.setForeground(Color.WHITE);
        b.setFont(NEGRITA);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JLabel titulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(TITULO);
        return l;
    }

    public static JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(TEXTO);
        return l;
    }

    public static void tabla(JTable tabla) {
        tabla.setFont(TEXTO);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setGridColor(FILA_ALTERNA);
        tabla.getTableHeader().setReorderingAllowed(false);

        JTableHeader encabezado = tabla.getTableHeader();
        encabezado.setBackground(AZUL_TABLA);
        encabezado.setForeground(Color.WHITE);
        encabezado.setFont(NEGRITA);
    }
}
