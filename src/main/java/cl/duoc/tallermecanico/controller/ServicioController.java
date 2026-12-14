package cl.duoc.tallermecanico.controller;

import cl.duoc.tallermecanico.config.DAOFactory;
import cl.duoc.tallermecanico.model.Servicio;
import cl.duoc.tallermecanico.repository.TallerRepository;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import java.io.IOException;

public class ServicioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtPrecio;

    @FXML private TableView<Servicio> tablaServicios;
    @FXML private TableColumn<Servicio, Number> colId;
    @FXML private TableColumn<Servicio, String> colNombre;
    @FXML private TableColumn<Servicio, String> colDescripcion;
    @FXML private TableColumn<Servicio, Number> colPrecio;

    private TallerRepository repository;

    @FXML
    public void initialize() {
        repository = DAOFactory.crearRepository();

        configurarTabla();
        cargarServicios();

        tablaServicios.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        txtNombre.setText(seleccionado.getNombre());
                        txtDescripcion.setText(seleccionado.getDescripcion());
                        txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
                    }
                });
    }

    private void configurarTabla() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdServicio()));

        colNombre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNombre()));

        colDescripcion.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getDescripcion()));

        colPrecio.setCellValueFactory(data ->
                new javafx.beans.property.SimpleDoubleProperty(
                        data.getValue().getPrecio()));
    }

    private void cargarServicios() {
        tablaServicios.setItems(
                FXCollections.observableArrayList(repository.obtenerServicios())
        );
    }

    @FXML
    private void guardarServicio() {
        try {
            Servicio servicio = new Servicio(
                    txtNombre.getText(),
                    txtDescripcion.getText(),
                    Double.parseDouble(txtPrecio.getText())
            );

            if (repository.insertarServicio(servicio)) {
                cargarServicios();
                limpiarCampos();
                mostrarMensaje("Servicio guardado correctamente.");
            } else {
                mostrarMensaje("No se pudo guardar el servicio.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("El precio debe ser un número válido.");
        }
    }

    @FXML
    private void actualizarServicio() {
        Servicio seleccionado =
                tablaServicios.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un servicio.");
            return;
        }

        try {
            seleccionado.setNombre(txtNombre.getText());
            seleccionado.setDescripcion(txtDescripcion.getText());
            seleccionado.setPrecio(Double.parseDouble(txtPrecio.getText()));

            if (repository.actualizarServicio(seleccionado)) {
                cargarServicios();
                limpiarCampos();
                mostrarMensaje("Servicio actualizado correctamente.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("El precio debe ser un número válido.");
        }
    }

    @FXML
    private void eliminarServicio() {
        Servicio seleccionado =
                tablaServicios.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un servicio.");
            return;
        }

        if (repository.eliminarServicio(seleccionado.getIdServicio())) {
            cargarServicios();
            limpiarCampos();
            mostrarMensaje("Servicio eliminado correctamente.");
        } else {
            mostrarMensaje("No se pudo eliminar el servicio.");
        }
    }

    @FXML
    private void limpiarCampos() {
        txtNombre.clear();
        txtDescripcion.clear();
        txtPrecio.clear();
        tablaServicios.getSelectionModel().clearSelection();
    }

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    public void volverMenu(ActionEvent actionEvent) {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource(
                            "/cl/duoc/tallermecanico/view/menu-view.fxml"
                    )
            );

            Stage stage = (Stage) ((Node) actionEvent.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    }