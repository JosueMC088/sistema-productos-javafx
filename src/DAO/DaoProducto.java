package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Controller.ConectarBD;
import Controller.Producto;

public class DaoProducto {
    private ConectarBD conectarbd = ConectarBD.getInstancia();
    private static final String sacardatos = "SELECT * FROM productos ORDER BY id";
    private static final String agregarDato = "INSERT INTO productos (nombre,precio,cantidad,usuario_id) VALUES(?,?,?,?)";

    public List<Producto> getProductos() throws SQLException {
        List<Producto> listProductos = new ArrayList<>();

        try (Connection con = conectarbd.conectar();
                PreparedStatement stms = con.prepareStatement(sacardatos);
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
                PreparedStatement stm = con.prepareStatement(agregarDato)) {
            stm.setString(1, nombre);
            stm.setDouble(2, precio);
            stm.setInt(3, cantidad);
            stm.setInt(4, id_user);
            stm.executeUpdate();

        }
    }

}
