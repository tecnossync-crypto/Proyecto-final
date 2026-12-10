package dao;

import java.util.List;

/*
 * PATRON DE DISEÑO: DAO (Data Access Object)
 * Esta interfaz define las operaciones del CRUD. Las ventanas nunca escriben SQL,
 * solo llaman a estos metodos. Todo el SQL queda en UsuarioDAO y ProductoDAO.
 *
 * ABSTRACCION / POLIMORFISMO: es una interfaz generica, cada DAO la implementa
 * para su propia tabla.
 */
public interface Dao<T> {

    List<T> listar();

    boolean insertar(T objeto);

    boolean actualizar(T objeto);

    boolean eliminar(int id);
}
