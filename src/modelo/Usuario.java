package modelo;

/*
 * HERENCIA: Usuario hereda de Persona, y Persona de Entidad.
 * Asi Usuario tiene id, nombre, apellido, telefono y email sin repetir codigo,
 * y solo agrega lo propio: el nombre de usuario y la contraseña.
 */
public class Usuario extends Persona {

    // ENCAPSULAMIENTO
    private String userName;
    private String password;

    public Usuario() {
    }

    public Usuario(String userName, String nombre, String apellido, String telefono, String email, String password) {
        this.userName = userName;
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        setEmail(email);
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // POLIMORFISMO: sobrescribe el metodo abstracto de Entidad
    @Override
    public String getDescripcion() {
        return "el usuario " + userName + " (" + getNombreCompleto() + ")";
    }
}
