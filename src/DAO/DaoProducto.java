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
    private String sacardatos = "SELECT * FROM productos ORDER BY id";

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

}
