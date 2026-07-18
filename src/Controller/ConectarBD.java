package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBD {

    // Credenciales
    private static ConectarBD instancia;
    private String url = "jdbc:postgresql://localhost:5432/sistema_bancario";
    private String user = "postgres";
    private String password = "josuefran";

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
