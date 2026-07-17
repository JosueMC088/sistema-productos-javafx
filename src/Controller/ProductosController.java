package Controller;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import DAO.DaoProducto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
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

    // Variables Extras
    private int id_usuario;

    // Funciones de boton
    @FXML
    private void onagregar() {
        // 1. Validación de campos vacíos
        if (txtProducto.getText().isBlank() || txtCantidad.getText().isBlank() || txtPrecio.getText().isBlank()) {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Error de Datos");
            alerta.setHeaderText("Llenar todos los datos");
            alerta.setContentText("Todos los campos deben estar llenos");
            alerta.showAndWait();
            return;
        }

        // 2. Intentamos convertir los datos (Casteo)
        try {
            // Pasamos el texto por nuestro método para poner la primera letra mayúscula
            String nombreFinal = formatoTitulo(txtProducto.getText());

            double precioFinal = Double.parseDouble(txtPrecio.getText());
            int cantidadFinal = Integer.parseInt(txtCantidad.getText());

            if (precioFinal < 0 || cantidadFinal < 0) {
                throw new NumberFormatException();
            }

            daoProducto.agregarSQL(nombreFinal, precioFinal, cantidadFinal, id_usuario);
            refrescarTabla();

            System.out.println("Producto guardado temporalmente: " + nombreFinal + " | Precio: " + precioFinal
                    + " | Cantidad: " + cantidadFinal);

            // 3. Limpiamos las cajas de texto para que queden listas para otro producto
            txtProducto.clear();
            txtPrecio.clear();
            txtCantidad.clear();

        } catch (NumberFormatException e) {
            // Atrapa el error si el usuario escribió texto en Precio o Cantidad
            milogger.log(Level.WARNING, "Error al castear los valores del TextField en onagregar");
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error de Formato");
            alerta.setHeaderText("Datos numéricos inválidos");
            alerta.setContentText(
                    "Asegúrate de que el Precio (Ej. 15.50) y la Cantidad sean números válidos y positivos.");
            alerta.showAndWait();

        } catch (SQLException e) {
            milogger.log(Level.SEVERE, "Error al guardar en base de datos: " + e.getMessage());
            Alert alerta = new Alert(AlertType.ERROR);
            alerta.setTitle("Error de Base de Datos");
            alerta.setHeaderText("No se pudo guardar el producto");
            alerta.setContentText("Hubo un problema de comunicación con PostgreSQL.");
            alerta.showAndWait();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        System.out.println("Cambio de pantalla");
    }

    @FXML
    private void onBorrar() {
        System.out.println("Cambio de pantalla");
    }

    public void usuarioActual(String usuario, int id) {
        textUsuario.setText("Usuario " + usuario);
        id_usuario = id;
    }

    private void refrescarTabla() throws SQLException {
        listaActualizada.setAll(daoProducto.getProductos());
    }

    public String formatoTitulo(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }

        String[] palabras = texto.toLowerCase().split(" ");
        StringBuilder resultado = new StringBuilder();

        for (String palabra : palabras) {
            if (!palabra.isEmpty()) {
                resultado.append(Character.toUpperCase(palabra.charAt(0)))
                        .append(palabra.substring(1))
                        .append(" ");
            }
        }
        return resultado.toString().trim();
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
    }

}