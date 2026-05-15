package Controller;

import java.util.Optional;

import Dao.UsuarioDAO;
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
            UsuarioDAO daoUser = new UsuarioDAO();
            Optional<Usuario> resul = daoUser.buscarDato(usuario);
            if (resul.isPresent()) {
                Usuario usuarioEncontrado = resul.get();
                System.out.println("Nombre: " + usuarioEncontrado.getNombre() + "  |Contraseña: "
                        + usuarioEncontrado.getPassword());

            } else {
                Alert alerta = new Alert(AlertType.WARNING);
                alerta.setTitle("Error de Acceso");
                alerta.setContentText("usuario o contraseña incorrecta");
                alerta.setHeaderText("Credneciales incorrectas");
                alerta.showAndWait();
                return;
            }

        } catch (Exception e) {

        }

    }
}
