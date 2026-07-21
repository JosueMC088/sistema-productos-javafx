package main.java.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.Config.ConectarBD;
import main.java.Model.Producto;

public class DaoProducto {
    private ConectarBD conectarbd = ConectarBD.getInstancia();

    // BUENA PRÁCTICA: Variables de consulta como constantes estáticas
    private static final String SACARDATOS = "SELECT * FROM productos ORDER BY id";
    private static final String AGREGARDATO = "INSERT INTO productos (nombre,precio,cantidad,usuario_id) VALUES(?,?,?,?)";
    private static final String ACTUALIZAR_DATO = "UPDATE productos SET nombre = ?, precio = ?, cantidad = ? WHERE id = ?";
    private static final String BORRAR_DATO = "DELETE FROM productos WHERE id = ?";

    public List<Producto> getProductos() throws SQLException {
        List<Producto> listProductos = new ArrayList<>();

        try (Connection con = conectarbd.conectar();
                PreparedStatement stms = con.prepareStatement(SACARDATOS);
                ResultSet rs = stms.executeQuery()) {

            while (rs.next()) {
                listProductos.add(new Producto(rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getInt("usuario_id")));
            }
        }
        return listProductos;
    }

    public void agregarSQL(String nombre, double precio, int cantidad, int id_user) throws SQLException {
        try (Connection con = conectarbd.conectar();
                PreparedStatement stm = con.prepareStatement(AGREGARDATO)) {
            stm.setString(1, nombre);
            stm.setDouble(2, precio);
            stm.setInt(3, cantidad);
            stm.setInt(4, id_user);
            stm.executeUpdate();
        }
    }

    // Método para Actualizar
    public void actualizarSQL(int id, String nombre, double precio, int cantidad) throws SQLException {
        try (Connection con = conectarbd.conectar();
                PreparedStatement stm = con.prepareStatement(ACTUALIZAR_DATO)) {
            stm.setString(1, nombre);
            stm.setDouble(2, precio);
            stm.setInt(3, cantidad);
            stm.setInt(4, id); // El ID va al final para el WHERE
            stm.executeUpdate();
        }
    }

    // Método para Borrar
    public void borrarSQL(int id) throws SQLException {
        try (Connection con = conectarbd.conectar();
                PreparedStatement stm = con.prepareStatement(BORRAR_DATO)) {
            stm.setInt(1, id);
            stm.executeUpdate();
        }
    }
}