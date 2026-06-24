package Controller;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import DAO.DaoUsuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class UsuarioController implements Initializable {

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

    @FXML
    private void onDesbloqueo() {
        System.out.println("cambio de Pantalla");
    }

    @FXML
    private void onrefrescar() {
        System.out.println("cambio de Pantalla");
    }

    private void refrescarTabla() throws SQLException {

        listaActualizada.setAll(dao.sacarDatos());
    }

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
