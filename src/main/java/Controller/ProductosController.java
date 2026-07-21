package main.java.Controller;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import main.java.DAO.DaoProducto;
import main.java.Model.Producto;
import main.java.util.GestorLog;

public class ProductosController implements Initializable {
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
    private TableColumn<Producto, Double> columPrecio;
    @FXML
    private TableColumn<Producto, Integer> columCantidad;

    private ObservableList<Producto> listaActualizada = FXCollections.observableArrayList();
    DaoProducto daoProducto = new DaoProducto();

    @FXML
    private TextField txtProducto;
    @FXML
    private TextField txtPrecio;
    @FXML
    private TextField txtCantidad;

    @FXML
    private Button btonAceptar;
    @FXML
    private Button btonActualizar;
    @FXML
    private Button btonBorrar;

    private int id_usuario;

    @FXML
    private void onagregar() {
        if (txtProducto.getText().isBlank() || txtCantidad.getText().isBlank() || txtPrecio.getText().isBlank()) {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Error de Datos");
            alerta.setHeaderText("Llenar todos los datos");
            alerta.setContentText("Todos los campos deben estar llenos");
            alerta.showAndWait();
            return;
        }

        try {
            String nombreFinal = formatoTitulo(txtProducto.getText());
            double precioFinal = Double.parseDouble(txtPrecio.getText());
            int cantidadFinal = Integer.parseInt(txtCantidad.getText());

            if (precioFinal < 0 || cantidadFinal < 0) {
                throw new NumberFormatException();
            }

            daoProducto.agregarSQL(nombreFinal, precioFinal, cantidadFinal, id_usuario);
            refrescarTabla();

            milogger.log(Level.INFO, "El usuario ID " + id_usuario + " agregó el producto: " + nombreFinal);

            limpiarCampos();

        } catch (NumberFormatException e) {
            milogger.log(Level.WARNING, "Error al castear valores en onagregar");
            mostrarAlertaError("Error de Formato", "Datos numéricos inválidos",
                    "Asegúrate de que el Precio (Ej. 15.50) y la Cantidad sean números válidos y positivos.");
        } catch (SQLException e) {
            milogger.log(Level.SEVERE, "Error al guardar en base de datos: " + e.getMessage());
            mostrarAlertaError("Error de Base de Datos", "No se pudo guardar",
                    "Hubo un problema de comunicación con PostgreSQL.");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        // 1. Verificamos que el usuario haya seleccionado algo de la tabla
        Producto productoSeleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (productoSeleccionado == null) {
            mostrarAlertaError("Selección Requerida", null,
                    "Por favor, selecciona un producto de la tabla para actualizar.");
            return;
        }

        // 2. Verificamos campos vacíos
        if (txtProducto.getText().isBlank() || txtCantidad.getText().isBlank() || txtPrecio.getText().isBlank()) {
            mostrarAlertaError("Error de Datos", "Llenar todos los datos",
                    "Los campos no pueden quedar vacíos al actualizar.");
            return;
        }

        try {
            String nombreFinal = formatoTitulo(txtProducto.getText());
            double precioFinal = Double.parseDouble(txtPrecio.getText());
            int cantidadFinal = Integer.parseInt(txtCantidad.getText());

            if (precioFinal < 0 || cantidadFinal < 0) {
                throw new NumberFormatException();
            }

            // 3. Tomamos el ID del producto directamente de la selección de la tabla (no de
            // un campo de texto)
            int idProducto = productoSeleccionado.getId();

            daoProducto.actualizarSQL(idProducto, nombreFinal, precioFinal, cantidadFinal);
            refrescarTabla();

            milogger.log(Level.INFO, "El usuario ID " + id_usuario + " actualizó el producto ID: " + idProducto);
            limpiarCampos();

        } catch (NumberFormatException e) {
            milogger.log(Level.WARNING, "Error de formato al actualizar");
            mostrarAlertaError("Error de Formato", "Datos numéricos inválidos", "Verifica el precio y la cantidad.");
        } catch (SQLException e) {
            milogger.log(Level.SEVERE, "Error al actualizar en BD: " + e.getMessage());
            mostrarAlertaError("Error de Base de Datos", "No se pudo actualizar", "Verifica la conexión a PostgreSQL.");
        }
    }

    @FXML
    private void onBorrar() {
        Producto productoSeleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (productoSeleccionado == null) {
            mostrarAlertaError("Selección Requerida", null,
                    "Por favor, selecciona un producto de la tabla para borrar.");
            return;
        }

        try {
            int idProducto = productoSeleccionado.getId();

            daoProducto.borrarSQL(idProducto);
            refrescarTabla();

            milogger.log(Level.INFO, "El usuario ID " + id_usuario + " borró el producto ID: " + idProducto);
            limpiarCampos();

        } catch (SQLException e) {
            milogger.log(Level.SEVERE, "Error al borrar en BD: " + e.getMessage());
            mostrarAlertaError("Error de Base de Datos", "No se pudo borrar", "Verifica la conexión a PostgreSQL.");
        }
    }

    public void usuarioActual(String usuario, int id) {
        textUsuario.setText("Usuario " + usuario);
        id_usuario = id;
    }

    private void refrescarTabla() throws SQLException {
        listaActualizada.setAll(daoProducto.getProductos());
    }

    // BUENA PRÁCTICA: Método reutilizable para limpiar campos
    private void limpiarCampos() {
        txtProducto.clear();
        txtPrecio.clear();
        txtCantidad.clear();
        // Deseleccionamos la tabla para que no quede marcado el producto anterior
        tablaProductos.getSelectionModel().clearSelection();
    }

    // BUENA PRÁCTICA: Método reutilizable para no repetir el código de las alertas
    // de error
    private void mostrarAlertaError(String titulo, String cabecera, String contenido) {
        Alert alerta = new Alert(AlertType.ERROR);
        alerta.setTitle(titulo);
        alerta.setHeaderText(cabecera);
        alerta.setContentText(contenido);
        alerta.showAndWait();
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

        // BUENA PRÁCTICA: Listener para que al seleccionar un producto en la tabla, sus
        // datos llenen los TextFields automáticamente
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevoSeleccionado) -> {
            if (nuevoSeleccionado != null) {
                txtProducto.setText(nuevoSeleccionado.getNombre());
                txtPrecio.setText(String.valueOf(nuevoSeleccionado.getPrecio()));
                txtCantidad.setText(String.valueOf(nuevoSeleccionado.getCantidad()));
            }
        });

        try {
            refrescarTabla();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}