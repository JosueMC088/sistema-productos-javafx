package Controller;

import javafx.scene.control.Label;
import java.util.logging.Logger;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ProductosController {
    private static final Logger milogger = GestorLog.getLogger(ProductosController.class);

    // Variables FXML
    @FXML
    private Label textUsuario;
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, Integer> columID;
    @FXML
    private TableColumn<Producto, String> columNombre;
    @FXML
    private TableColumn<Producto, String> columPrecio;
    @FXML
    private TableColumn<Producto, String> colimCantidad;
    @FXML
    private TableColumn<Producto, String> columUsuario;

    @FXML
    private void onagregar() {
        System.out.println("Cambio de pantalla");
    }

    public void usuarioActual(String usuario) {
        textUsuario.setText("Usuario " + usuario);
    }

}
