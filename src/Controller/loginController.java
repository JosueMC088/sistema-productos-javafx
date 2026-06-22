package Controller;

import java.sql.SQLException;
import java.util.Optional;

import DAO.DaoUsuario;
import Error.UsuarioBloqueadoException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class loginController {
    @FXML
    private TextField txtUsuario, txtContraseña;
    @FXML
    private Button btonEntrar;

    @FXML
    private void Iniciar() {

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
                        System.out.println("Vista de administrador..");

                    } else {
                        System.out.println("Vista de usuario...");
                    }

                } else {
                    daoUser.IncrementodeBloqueo(usuario);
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

            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Acceso Denegado");
            alerta.setHeaderText("Cuenta Suspendida");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();

        } catch (SQLException e) {

            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error del Sistema");
            alerta.setHeaderText("Servidor no disponible");
            alerta.setContentText("No se pudo conectar con la base de datos de PostgreSQL.");
            alerta.showAndWait();
        }

    }
}
