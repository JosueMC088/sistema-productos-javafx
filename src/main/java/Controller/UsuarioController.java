package main.java.Controller;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import main.java.DAO.DaoUsuario;
import main.java.Model.Usuario;
import main.java.util.GestorLog;

public class UsuarioController implements Initializable {
    private static final Logger milogger = GestorLog.getLogger(UsuarioController.class);

    // Variables Necesarias
    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtCantidad;

    @FXML
    private TableView<Usuario> tablaUsuario;

    @FXML
    private TableColumn<Usuario, Integer> colId;

    @FXML
    private TableColumn<Usuario, String> colNombre;

    @FXML
    private TableColumn<Usuario, Boolean> colAdmin;

    @FXML
    private TableColumn<Usuario, Boolean> colBloqueo;

    private ObservableList<Usuario> listaActualizada = FXCollections.observableArrayList();
    private DaoUsuario dao = new DaoUsuario();

    // Funciones--------------------------------
    @FXML
    private void onAgregar() {
        System.out.println("cambio de Pantalla");
    }

    // Desbloqueo a personas por intentos| unidamentes rool admin
    @FXML
    private void onDesbloqueo() throws SQLException {
        Usuario seleccionado = tablaUsuario.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {

            // registro en bitacora
            milogger.log(Level.WARNING, "No se selecciono un usuario");

            Alert alerta = new Alert(AlertType.INFORMATION);
            alerta.setTitle("Error de operacion");
            alerta.setContentText("Selecciona un usario a desbloquear");
            alerta.setHeaderText("Con cuidado");
            alerta.showAndWait();
            alerta.close();
            return;

        } else {
            milogger.log(Level.INFO, "Usuario " + seleccionado.getNombre() + " desbloqueado");
            dao.Desbloqueo(seleccionado.getNombre());
            refrescarTabla();

        }

    }

    @FXML
    private void onrefrescar() throws SQLException {
        refrescarTabla();
    }

    private void refrescarTabla() throws SQLException {

        listaActualizada.setAll(dao.sacarDatos());
    }

    // Inicializa la tabla con datos
    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colAdmin.setCellValueFactory(new PropertyValueFactory<>("admin"));
        colBloqueo.setCellValueFactory(new PropertyValueFactory<>("bloqueado"));

        tablaUsuario.setItems(listaActualizada);
        try {
            refrescarTabla();
        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

    }

}
