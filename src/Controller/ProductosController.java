package Controller;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Logger;

import DAO.DaoProducto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductosController implements Initializable {
    private static final Logger milogger = GestorLog.getLogger(ProductosController.class);

    // Variables FXML
    // Componentes de Tabla
    @FXML
    private Label textUsuario;
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, Integer> columID;
    @FXML
    private TableColumn<Producto, String> columNombre;
    @FXML
    private TableColumn<Producto, Double> columPrecio;
    @FXML
    private TableColumn<Producto, Integer> columCantidad;

    private ObservableList<Producto> listaActualizada = FXCollections.observableArrayList();
    DaoProducto daoProducto = new DaoProducto();

    // Texfield
    @FXML
    private TextField txtProducto;
    @FXML
    private TextField txtPrecio;
    @FXML
    private TextField txtCantidad;

    // Botones
    @FXML
    private Button btonAceptar;
    @FXML
    private Button btonActualizar;
    @FXML
    private Button btonBorrar;

    // Funciones de boton
    @FXML
    private void onagregar() {
        System.out.println("Cambio de pantalla");
    }

    @FXML
    private void onActualizar() {
        System.out.println("Cambio de pantalla");
    }

    @FXML
    private void onBorrar() {
        System.out.println("Cambio de pantalla");
    }

    public void usuarioActual(String usuario) {
        textUsuario.setText("Usuario " + usuario);
    }

    private void refrescarTabla() throws SQLException {
        listaActualizada.setAll(daoProducto.getProductos());
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        columID.setCellValueFactory(new PropertyValueFactory<>("id"));
        columNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        tablaProductos.setItems(listaActualizada);
        try {
            refrescarTabla();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    };

}
