package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * PATRON DE DISEÑO: SINGLETON
 * Esta clase solo permite crear un objeto de conexion para toda la aplicacion.
 * El constructor es privado y la unica forma de obtener la conexion es con
 * getInstancia(), asi no se abren conexiones nuevas cada vez que se consulta.
 */
public class ConexionBD {

    private static ConexionBD instancia;
    private Connection conexion;

    // true = base local de esta PC, false = base remota del profesor
    private final boolean usarBaseLocal = true;

    // ENCAPSULAMIENTO: los datos de conexion son privados, nadie los ve desde afuera

    // base remota (la que viene en el PDF)
    private final String urlRemota = "jdbc:mysql://almacenitla-db-itla-3837.e.aivencloud.com:25037/almacenitlafinal?sslMode=REQUIRED";
    private final String usuarioRemoto = "avnadmin";
    private final String claveRemota = "AVNS_pPa2xcIg1UbjOzcsoMg";

    // base local (MySQL/MariaDB instalado en la PC, se crea con base_de_datos.sql)
    private final String urlLocal = "jdbc:mysql://localhost:3306/almacenitlafinal";
    private final String usuarioLocal = "almacen";
    private final String claveLocal = "KVEc6L8VJTHcvMeN";

    private ConexionBD() {
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection getConexion() throws SQLException {
        // si la conexion se cerro o se cayo, se vuelve a abrir
        if (conexion == null || conexion.isClosed() || !conexion.isValid(3)) {
            if (usarBaseLocal) {
                conexion = DriverManager.getConnection(urlLocal, usuarioLocal, claveLocal);
            } else {
                conexion = DriverManager.getConnection(urlRemota, usuarioRemoto, claveRemota);
            }
        }
        return conexion;
    }
}
