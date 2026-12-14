package cl.duoc.tallermecanico.controller;

import cl.duoc.tallermecanico.config.DAOFactory;
import cl.duoc.tallermecanico.model.OrdenTrabajo;
import cl.duoc.tallermecanico.repository.TallerRepository;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class OrdenTrabajoController {

    @FXML private TextField txtIdVehiculo;
    @FXML private DatePicker dpFechaIngreso;
    @FXML private DatePicker dpFechaEntrega;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtObservaciones;

    @FXML private TableView<OrdenTrabajo> tablaOrdenes;
    @FXML private TableColumn<OrdenTrabajo, Number> colId;
    @FXML private TableColumn<OrdenTrabajo, Number> colVehiculo;
    @FXML private TableColumn<OrdenTrabajo, String> colFechaIngreso;
    @FXML private TableColumn<OrdenTrabajo, String> colFechaEntrega;
    @FXML private TableColumn<OrdenTrabajo, String> colEstado;
    @FXML private TableColumn<OrdenTrabajo, String> colObservaciones;

    private TallerRepository repository;

    @FXML
    public void initialize() {
        repository = DAOFactory.crearRepository();

        cmbEstado.setItems(FXCollections.observableArrayList(
                "Pendiente", "En reparación", "Terminado", "Entregado"
        ));

        configurarTabla();
        cargarOrdenes();

        tablaOrdenes.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        txtIdVehiculo.setText(String.valueOf(seleccionado.getIdVehiculo()));
                        dpFechaIngreso.setValue(seleccionado.getFechaIngreso());
                        dpFechaEntrega.setValue(seleccionado.getFechaEntrega());
                        cmbEstado.setValue(seleccionado.getEstado());
                        txtObservaciones.setText(seleccionado.getObservaciones());
                    }
                });
    }

    private void configurarTabla() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdOrden()));

        colVehiculo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdVehiculo()));

        colFechaIngreso.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(data.getValue().getFechaIngreso())));

        colFechaEntrega.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(data.getValue().getFechaEntrega())));

        colEstado.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getEstado()));

        colObservaciones.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getObservaciones()));
    }

    private void cargarOrdenes() {
        tablaOrdenes.setItems(
                FXCollections.observableArrayList(repository.obtenerOrdenes())
        );
    }

    @FXML
    private void guardarOrden() {
        try {
            int idVehiculo = Integer.parseInt(txtIdVehiculo.getText());
            LocalDate fechaIngreso = dpFechaIngreso.getValue();

            if (fechaIngreso == null || cmbEstado.getValue() == null) {
                mostrarMensaje("Completa la fecha de ingreso y el estado.");
                return;
            }

            OrdenTrabajo orden = new OrdenTrabajo(
                    idVehiculo,
                    fechaIngreso,
                    dpFechaEntrega.getValue(),
                    cmbEstado.getValue(),
                    txtObservaciones.getText()
            );

            if (repository.insertarOrden(orden)) {
                cargarOrdenes();
                limpiarCampos();
                mostrarMensaje("Orden guardada correctamente.");
            } else {
                mostrarMensaje("No se pudo guardar la orden.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("El ID del vehículo debe ser un número.");
        }
    }

    @FXML
    private void actualizarOrden() {
        OrdenTrabajo seleccionada =
                tablaOrdenes.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarMensaje("Selecciona una orden.");
            return;
        }

        try {
            if (dpFechaIngreso.getValue() == null || cmbEstado.getValue() == null) {
                mostrarMensaje("Completa la fecha de ingreso y el estado.");
                return;
            }

            seleccionada.setIdVehiculo(Integer.parseInt(txtIdVehiculo.getText()));
            seleccionada.setFechaIngreso(dpFechaIngreso.getValue());
            seleccionada.setFechaEntrega(dpFechaEntrega.getValue());
            seleccionada.setEstado(cmbEstado.getValue());
            seleccionada.setObservaciones(txtObservaciones.getText());

            if (repository.actualizarOrden(seleccionada)) {
                cargarOrdenes();
                limpiarCampos();
                mostrarMensaje("Orden actualizada correctamente.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("El ID del vehículo debe ser un número.");
        }
    }

    @FXML
    private void eliminarOrden() {
        OrdenTrabajo seleccionada =
                tablaOrdenes.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarMensaje("Selecciona una orden.");
            return;
        }

        if (repository.eliminarOrden(seleccionada.getIdOrden())) {
            cargarOrdenes();
            limpiarCampos();
            mostrarMensaje("Orden eliminada correctamente.");
        } else {
            mostrarMensaje("No se pudo eliminar la orden.");
        }
    }

    @FXML
    private void limpiarCampos() {
        txtIdVehiculo.clear();
        dpFechaIngreso.setValue(null);
        dpFechaEntrega.setValue(null);
        cmbEstado.setValue(null);
        txtObservaciones.clear();
        tablaOrdenes.getSelectionModel().clearSelection();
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