package cl.duoc.tallermecanico;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/cl/duoc/tallermecanico/view/ordenes-view.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Sistema de Gestión - Taller Mecánico");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}