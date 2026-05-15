package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Controller.ConectarBD;
import Controller.Usuario;

public class UsuarioDAO {
    private ConectarBD conectarbd = ConectarBD.getInstancia();
    private String sacarDatos = "SELECT * FROM usuarios";
    private String buscardato = "SELECT * FROM usuarios WHERE nombre = ?";

    public Optional<Usuario> buscarDato(String userBuscado) throws SQLException {

        try (Connection con = conectarbd.conectar();
                PreparedStatement stms = con.prepareStatement(buscardato)) {

            stms.setString(1, userBuscado);

            try (ResultSet rs = stms.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("password"));
                    return Optional.of(usuario);

                } else {
                    return Optional.empty();
                }
            }
        }
    }

    public List<Usuario> sacarDatos() throws SQLException {
        List<Usuario> listUsuarios = new ArrayList<>();

        try (Connection con = conectarbd.conectar();
                PreparedStatement tms = con.prepareStatement(sacarDatos);
                ResultSet rs = tms.executeQuery()) {

            while (rs.next()) {
                listUsuarios.add(new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("password")));
            }
        }

        return listUsuarios;
    }

}
