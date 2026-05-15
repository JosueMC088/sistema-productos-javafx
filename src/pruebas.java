import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import Controller.Usuario;
import Dao.UsuarioDAO;
import Error.SacarDAOException01;

public class pruebas {
    public static void main(String[] args) throws SQLException, SacarDAOException01 {

        UsuarioDAO userDAO = new UsuarioDAO();

        List<Usuario> lista = userDAO.sacarDatos();

        if (lista.isEmpty()) {
            System.out.println("No se encontraron usuarios en la base de datos o la conexión falló.");
        } else {
            System.out.println("--- Lista de Usuarios ---");

            for (Usuario u : lista) {
                System.out
                        .println("ID: " + u.getId() + " | Nombre: " + u.getNombre() + " |Password: " + u.getPassword());
            }
        }

    }
}