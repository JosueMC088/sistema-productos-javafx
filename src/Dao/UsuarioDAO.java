package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Controller.ConectarBD;
import Controller.Usuario;
import Error.SacarDAOException01;

public class UsuarioDAO {
    private ConectarBD conectarbd = ConectarBD.getInstancia();

    private String sacarDatos = "SELECT * FROM usuarios";

    public List<Usuario> sacarDatos() throws SacarDAOException01 {
        List<Usuario> listUsuarios = new ArrayList<>();

        try (Connection con = conectarbd.conectar();
                PreparedStatement tms = con.prepareStatement(sacarDatos);
                ResultSet rs = tms.executeQuery();) {

            while (rs.next()) {
                listUsuarios.add(new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("password")));
            }

        } catch (Exception e) {
            throw new SacarDAOException01();
        }

        return listUsuarios;
    }

}
