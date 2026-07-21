package main.java.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Nuevas importaciones para leer archivos
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConectarBD {

    private static ConectarBD instancia;

    // Las variables ya no tienen texto fijo
    private String url;
    private String user;
    private String password;

    // En el constructor leemos el archivo
    private ConectarBD() {
        Properties prop = new Properties();

        // Abrir y leer el archivo database.properties
        try (FileInputStream entrada = new FileInputStream("src/database.properties")) {

            prop.load(entrada); // Carga todas las líneas del archivo

            this.url = prop.getProperty("db.url");
            this.user = prop.getProperty("db.user");
            this.password = prop.getProperty("db.password");

        } catch (IOException e) {
            System.err.println("Error crítico: No se encontró o no se pudo leer 'database.properties'");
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