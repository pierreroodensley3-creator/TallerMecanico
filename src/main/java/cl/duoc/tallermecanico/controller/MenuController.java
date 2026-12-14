
package cl.duoc.tallermecanico.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {

    private void cambiarPantalla(ActionEvent event, String archivo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/tallermecanico/view/" + archivo
                    )
            );

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void abrirClientes(ActionEvent event) {
        cambiarPantalla(event, "clientes-view.fxml");
    }

    public void abrirVehiculos(ActionEvent event) {
        cambiarPantalla(event, "vehiculos-view.fxml");
    }

    public void abrirServicios(ActionEvent event) {
        cambiarPantalla(event, "servicios-view.fxml");
    }

    public void abrirOrdenes(ActionEvent event) {
        cambiarPantalla(event, "ordenes-view.fxml");
    }

    public void abrirDetalles(ActionEvent event) {
        cambiarPantalla(event, "detalle-orden-view.fxml");
    }
}
