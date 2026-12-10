package modelo;

/*
 * ABSTRACCION: clase abstracta que representa cualquier registro de la base de datos.
 * No se puede crear un objeto "Entidad" directamente, solo de sus hijas
 * (Usuario y Producto). Todas tienen un id y deben decir como se describen.
 */
public abstract class Entidad {

    // ENCAPSULAMIENTO: atributo privado, se accede con get y set
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // POLIMORFISMO: cada clase hija implementa este metodo a su manera
    public abstract String getDescripcion();
}
