package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBD {
    private static ConectarBD instancia;
    private String user = "jdbc:postgresql://localhost:5432/sistema_bancario";;
    private String password = "postgres";
    private String url = "josuefran";

    private ConectarBD() {
    }

    public static ConectarBD getInstancia() {
        if (instancia == null) {
            instancia = new ConectarBD();
        }
        return instancia;
    }

    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, user, password);

    }

}
