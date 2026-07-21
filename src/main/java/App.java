package main.java;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    public void start(Stage arg0) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/View/VistaLogin.fxml"));

        Scene escena = new Scene(root);

        arg0.setTitle("Inicio de Sesion");
        arg0.setScene(escena);
        arg0.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}