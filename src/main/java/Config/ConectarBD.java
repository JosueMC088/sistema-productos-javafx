package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Cambiamos FileInputStream por InputStream
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConectarBD {

    private static ConectarBD instancia;

    private String url;
    private String user;
    private String password;

    private ConectarBD() {
        Properties prop = new Properties();

        // Magia de Maven: Le pedimos a Java que busque el archivo dentro del classpath
        // (resources)
        try (InputStream entrada = getClass().getResourceAsStream("/database.properties")) {

            if (entrada == null) {
                System.err.println("Error crítico: No se encontró 'database.properties' en la carpeta resources");
                return;
            }

            prop.load(entrada);

            this.url = prop.getProperty("db.url");
            this.user = prop.getProperty("db.user");
            this.password = prop.getProperty("db.password");

        } catch (IOException e) {
            System.err.println("Error crítico al leer 'database.properties'");
            e.printStackTrace();
        }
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