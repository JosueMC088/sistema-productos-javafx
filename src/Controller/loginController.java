package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import DAO.DaoUsuario;
import Error.UsuarioBloqueadoException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class loginController {

    // Creacion de la bitacora logger
    private static final Logger milogger = Logger.getLogger(loginController.class.getName());
    static {
        try {
            // Creacion del logger y el true es para que escribaja abajo y no elimine
            FileHandler mifiHandler = new FileHandler("bitacora_login.log", true);
            // Formato legible
            mifiHandler.setFormatter(new SimpleFormatter());
            // Se registra el manejador
            milogger.addHandler(mifiHandler);

        } catch (IOException e) {
            System.err.println("CRITICO: No se pudo guardar en la bitacora");

        }
    }

    @FXML
    private TextField txtUsuario, txtContraseña;
    @FXML
    private Button btonEntrar;

    @FXML
    private void Iniciar() throws IOException {

        // Confirmacion de Campos llenos
        if (txtContraseña.getText().isBlank() || txtUsuario.getText().isBlank()) {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Error.. Campos Vacios");
            alerta.setContentText("Favor de Llenar todos los datos");
            alerta.setHeaderText("Error 402");
            alerta.showAndWait();
            return;
        }

        // Funcion principal del Boton
        String usuario = txtUsuario.getText();
        String contraseña = txtContraseña.getText();

        try {
            DaoUsuario daoUser = new DaoUsuario();
            Optional<Usuario> resul = daoUser.buscarDato(usuario);

            if (resul.isPresent()) {
                Usuario usuarioEncontrado = resul.get();

                if (usuarioEncontrado.isBloqueado()) {
                    throw new UsuarioBloqueadoException("El usuario " + usuario + " Esta bloqueado por seguridad");
                }
                if (usuarioEncontrado.getPassword().equals(contraseña)) {
                    if (usuarioEncontrado.isAdmin()) {
                        milogger.log(Level.INFO, "El Administrador " + usuario + " Inicio Correctamente");

                        System.out.println("Vista de administrador..");
                        cambiarPantalla("/View/VistaUsuario.fxml", "Produtos");

                    } else {
                        System.out.println("Vista de usuario...");
                    }

                } else {
                    daoUser.IncrementodeBloqueo(usuario);

                    milogger.log(Level.WARNING, "Intento fallido de inicio del usuario " + usuario);
                    Alert alerta = new Alert(AlertType.ERROR);
                    alerta.setTitle("Contraseña Incorrecta");
                    alerta.setHeaderText("Credenciales inválidas");
                    alerta.setContentText("La contraseña no coincide. Intento registrado.");
                    alerta.showAndWait();
                    return;
                }

            } else {
                Alert alerta = new Alert(AlertType.WARNING);
                alerta.setTitle("Error de Acceso");
                alerta.setContentText("usuario o contraseña incorrecta");
                alerta.setHeaderText("Credneciales incorrectas");
                alerta.showAndWait();

                return;
            }

        } catch (UsuarioBloqueadoException e) {

            milogger.log(Level.SEVERE, "El usuario " + usuario + " fue bloqueado por intentos");
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Acceso Denegado");
            alerta.setHeaderText("Cuenta Suspendida");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();

        } catch (SQLException e) {
            milogger.log(Level.SEVERE, "El servidor no responde");

            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error del Sistema");
            alerta.setHeaderText("Servidor no disponible");
            alerta.setContentText("No se pudo conectar con la base de datos de PostgreSQL.");
            alerta.showAndWait();
        }

    }

    private void cambiarPantalla(String fxmlPath, String titulo) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            Stage stage = (Stage) btonEntrar.getScene().getWindow();

            Scene nuevaventana = new Scene(root);
            stage.setScene(nuevaventana);
            stage.setTitle(titulo);
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            System.out.println(e.getMessage());
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Error en Pantalla");
            alert.setHeaderText("No se pudo cargar la Vista");
            alert.setContentText("Revisar la ruta de acceso de vista");
            alert.showAndWait();

        }
    }
}
