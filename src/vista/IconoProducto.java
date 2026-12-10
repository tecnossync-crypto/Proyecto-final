package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

// Icono de caja para el boton de Productos (ver comentario en IconoUsuario)
public class IconoProducto implements Icon {

    private int tam;

    public IconoProducto(int tam) {
        this.tam = tam;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(3));

        int m = tam / 6;
        int lado = tam - m * 2;
        // frente de la caja
        g2.drawRect(x + m, y + m + lado / 4, lado, lado * 3 / 4);
        // tapa
        g2.drawLine(x + m, y + m + lado / 4, x + m + lado / 4, y + m);
        g2.drawLine(x + m + lado, y + m + lado / 4, x + m + lado - lado / 4, y + m);
        g2.drawLine(x + m + lado / 4, y + m, x + m + lado - lado / 4, y + m);
        // cinta
        g2.drawLine(x + tam / 2, y + m + lado / 4, x + tam / 2, y + m + lado / 2);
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
