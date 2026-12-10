package principal;

import javax.swing.SwingUtilities;

import vista.VentanaLogin;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}
