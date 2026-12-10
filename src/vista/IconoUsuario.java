package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/*
 * Icono de persona dibujado con Java2D para el boton de Usuarios.
 * POLIMORFISMO: IconoUsuario e IconoProducto implementan la interfaz Icon,
 * el JButton solo llama a paintIcon() sin saber cual de los dos es.
 */
public class IconoUsuario implements Icon {

    private int tam;

    public IconoUsuario(int tam) {
        this.tam = tam;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(3));

        int cabeza = tam / 3;
        // cabeza
        g2.drawOval(x + (tam - cabeza) / 2, y + 4, cabeza, cabeza);
        // cuerpo
        g2.drawArc(x + tam / 6, y + cabeza + 10, tam * 2 / 3, tam, 0, 180);
        g2.dispose();
    }

    @Override
    public int getIconWidth() {
        return tam;
    }

    @Override
    public int getIconHeight() {
        return tam;
    }
}
