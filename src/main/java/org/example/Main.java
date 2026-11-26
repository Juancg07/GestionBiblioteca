
package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        MenuController.setStage(stage);

        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/principal.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Biblioteca - Menú Principal");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
