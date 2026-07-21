package main.java.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import main.java.Config.ConectarBD;
import main.java.Model.Usuario;

public class DaoUsuario {
    private ConectarBD conectarbd = ConectarBD.getInstancia();
    private static final String sacarDatos = "SELECT * FROM usuarios ORDER BY id";
    private static final String buscardato = "SELECT * FROM usuarios WHERE nombre = ?";
    private static final String sql = "UPDATE usuarios " +
            "SET intentos = intentos + 1, " +
            "    bloqueado = CASE WHEN intentos >= 3 THEN TRUE ELSE FALSE END " +
            "WHERE nombre = ? AND bloqueado = FALSE";
    private static final String sqlUpdate = "UPDATE usuarios SET bloqueado =?,intentos=0 WHERe nombre = ?";

    public Optional<Usuario> buscarDato(String userBuscado) throws SQLException {

        try (Connection con = conectarbd.conectar();
                PreparedStatement stms = con.prepareStatement(buscardato)) {

            stms.setString(1, userBuscado);

            try (ResultSet rs = stms.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("password"),
                            rs.getInt("intentos"),
                            rs.getBoolean("bloqueado"),
                            rs.getBoolean("admin"));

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
                        rs.getString("password"),
                        rs.getInt("intentos"),
                        rs.getBoolean("bloqueado"),
                        rs.getBoolean("admin")));
            }
        }

        return listUsuarios;
    }

    public void IncrementodeBloqueo(String nombre) throws SQLException {
        try (Connection con = conectarbd.conectar();
                PreparedStatement stms = con.prepareStatement(sql)) {

            stms.setString(1, nombre);
            stms.executeUpdate();

        }
    }

    public void Desbloqueo(String nombre) throws SQLException {
        try (Connection con = conectarbd.conectar();
                PreparedStatement stms = con.prepareStatement(sqlUpdate)) {
            stms.setBoolean(1, false);
            stms.setString(2, nombre);
            stms.executeUpdate();
            System.out.println("Usuario " + nombre + "desbloqueado..");

        }
    }
}
