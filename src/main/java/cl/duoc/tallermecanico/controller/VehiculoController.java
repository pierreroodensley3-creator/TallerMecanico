package cl.duoc.tallermecanico.controller;

import cl.duoc.tallermecanico.config.DAOFactory;
import cl.duoc.tallermecanico.model.Vehiculo;
import cl.duoc.tallermecanico.repository.TallerRepository;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import java.io.IOException;

public class VehiculoController {

    @FXML private TextField txtPatente;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtIdCliente;

    @FXML private TableView<Vehiculo> tablaVehiculos;
    @FXML private TableColumn<Vehiculo, Number> colId;
    @FXML private TableColumn<Vehiculo, String> colPatente;
    @FXML private TableColumn<Vehiculo, String> colMarca;
    @FXML private TableColumn<Vehiculo, String> colModelo;
    @FXML private TableColumn<Vehiculo, Number> colAnio;
    @FXML private TableColumn<Vehiculo, Number> colIdCliente;

    private TallerRepository repository;

    @FXML
    public void initialize() {
        repository = DAOFactory.crearRepository();

        configurarTabla();
        cargarVehiculos();

        tablaVehiculos.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        txtPatente.setText(seleccionado.getPatente());
                        txtMarca.setText(seleccionado.getMarca());
                        txtModelo.setText(seleccionado.getModelo());
                        txtAnio.setText(String.valueOf(seleccionado.getAnio()));
                        txtIdCliente.setText(String.valueOf(seleccionado.getIdCliente()));
                    }
                });
    }

    private void configurarTabla() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getIdVehiculo()));

        colPatente.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getPatente()));

        colMarca.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getMarca()));

        colModelo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getModelo()));

        colAnio.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getAnio()));

        colIdCliente.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getIdCliente()));
    }

    private void cargarVehiculos() {
        List<Vehiculo> vehiculos = repository.obtenerVehiculos();
        tablaVehiculos.setItems(FXCollections.observableArrayList(vehiculos));
    }

    @FXML
    private void guardarVehiculo() {
        try {
            Vehiculo vehiculo = new Vehiculo(
                    txtPatente.getText(),
                    txtMarca.getText(),
                    txtModelo.getText(),
                    Integer.parseInt(txtAnio.getText()),
                    Integer.parseInt(txtIdCliente.getText())
            );

            if (repository.insertarVehiculo(vehiculo)) {
                cargarVehiculos();
                limpiarCampos();
                mostrarMensaje("Vehículo guardado correctamente.");
            } else {
                mostrarMensaje("No se pudo guardar el vehículo.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("El año y el ID del cliente deben ser números.");
        }
    }

    @FXML
    private void actualizarVehiculo() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un vehículo.");
            return;
        }

        try {
            seleccionado.setPatente(txtPatente.getText());
            seleccionado.setMarca(txtMarca.getText());
            seleccionado.setModelo(txtModelo.getText());
            seleccionado.setAnio(Integer.parseInt(txtAnio.getText()));
            seleccionado.setIdCliente(Integer.parseInt(txtIdCliente.getText()));

            if (repository.actualizarVehiculo(seleccionado)) {
                cargarVehiculos();
                limpiarCampos();
                mostrarMensaje("Vehículo actualizado correctamente.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("El año y el ID del cliente deben ser números.");
        }
    }

    @FXML
    private void eliminarVehiculo() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un vehículo.");
            return;
        }

        if (repository.eliminarVehiculo(seleccionado.getIdVehiculo())) {
            cargarVehiculos();
            limpiarCampos();
            mostrarMensaje("Vehículo eliminado correctamente.");
        } else {
            mostrarMensaje("No se pudo eliminar el vehículo.");
        }
    }

    @FXML
    private void limpiarCampos() {
        txtPatente.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtIdCliente.clear();
        tablaVehiculos.getSelectionModel().clearSelection();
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