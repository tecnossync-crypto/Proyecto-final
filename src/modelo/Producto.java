package modelo;

/*
 * HERENCIA: Producto hereda de Entidad (recibe el id).
 */
public class Producto extends Entidad {

    // ENCAPSULAMIENTO
    private String nombre;
    private String marca;
    private String categoria;
    private int precio;
    private int cantidad;

    public Producto() {
    }

    public Producto(String nombre, String marca, String categoria, int precio, int cantidad) {
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // POLIMORFISMO: misma firma que en Usuario pero devuelve otra cosa
    @Override
    public String getDescripcion() {
        return "el producto " + nombre + " (" + marca + ")";
    }
}
