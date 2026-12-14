package cl.duoc.tallermecanico.controller;

import cl.duoc.tallermecanico.config.DAOFactory;
import cl.duoc.tallermecanico.model.DetalleOrden;
import cl.duoc.tallermecanico.repository.TallerRepository;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class DetalleOrdenController {

    @FXML private TextField txtIdOrden;
    @FXML private TextField txtIdServicio;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtPrecioAplicado;

    @FXML private TableView<DetalleOrden> tablaDetalles;
    @FXML private TableColumn<DetalleOrden, Number> colId;
    @FXML private TableColumn<DetalleOrden, Number> colIdOrden;
    @FXML private TableColumn<DetalleOrden, Number> colIdServicio;
    @FXML private TableColumn<DetalleOrden, Number> colCantidad;
    @FXML private TableColumn<DetalleOrden, Number> colPrecio;

    private TallerRepository repository;

    @FXML
    public void initialize() {
        repository = DAOFactory.crearRepository();

        configurarTabla();
        cargarDetalles();

        tablaDetalles.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        txtIdOrden.setText(String.valueOf(seleccionado.getIdOrden()));
                        txtIdServicio.setText(String.valueOf(seleccionado.getIdServicio()));
                        txtCantidad.setText(String.valueOf(seleccionado.getCantidad()));
                        txtPrecioAplicado.setText(String.valueOf(seleccionado.getPrecioAplicado()));
                    }
                });
    }

    private void configurarTabla() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdDetalle()));

        colIdOrden.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdOrden()));

        colIdServicio.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdServicio()));

        colCantidad.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getCantidad()));

        colPrecio.setCellValueFactory(data ->
                new javafx.beans.property.SimpleDoubleProperty(
                        data.getValue().getPrecioAplicado()));
    }

    private void cargarDetalles() {
        tablaDetalles.setItems(
                FXCollections.observableArrayList(repository.obtenerDetalles())
        );
    }

    @FXML
    private void guardarDetalle() {
        try {
            DetalleOrden detalle = new DetalleOrden(
                    Integer.parseInt(txtIdOrden.getText()),
                    Integer.parseInt(txtIdServicio.getText()),
                    Integer.parseInt(txtCantidad.getText()),
                    Double.parseDouble(txtPrecioAplicado.getText())
            );

            if (detalle.getCantidad() <= 0 || detalle.getPrecioAplicado() < 0) {
                mostrarMensaje("La cantidad debe ser positiva y el precio no negativo.");
                return;
            }

            if (repository.insertarDetalle(detalle)) {
                cargarDetalles();
                limpiarCampos();
                mostrarMensaje("Detalle guardado correctamente.");
            } else {
                mostrarMensaje("No se pudo guardar el detalle.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("Verifica los números ingresados.");
        }
    }

    @FXML
    private void actualizarDetalle() {
        DetalleOrden seleccionado =
                tablaDetalles.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un detalle.");
            return;
        }

        try {
            seleccionado.setIdOrden(Integer.parseInt(txtIdOrden.getText()));
            seleccionado.setIdServicio(Integer.parseInt(txtIdServicio.getText()));
            seleccionado.setCantidad(Integer.parseInt(txtCantidad.getText()));
            seleccionado.setPrecioAplicado(Double.parseDouble(txtPrecioAplicado.getText()));

            if (seleccionado.getCantidad() <= 0 || seleccionado.getPrecioAplicado() < 0) {
                mostrarMensaje("La cantidad debe ser positiva y el precio no negativo.");
                return;
            }

            if (repository.actualizarDetalle(seleccionado)) {
                cargarDetalles();
                limpiarCampos();
                mostrarMensaje("Detalle actualizado correctamente.");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("Verifica los números ingresados.");
        }
    }

    @FXML
    private void eliminarDetalle() {
        DetalleOrden seleccionado =
                tablaDetalles.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un detalle.");
            return;
        }

        if (repository.eliminarDetalle(seleccionado.getIdDetalle())) {
            cargarDetalles();
            limpiarCampos();
            mostrarMensaje("Detalle eliminado correctamente.");
        } else {
            mostrarMensaje("No se pudo eliminar el detalle.");
        }
    }

    @FXML
    private void limpiarCampos() {
        txtIdOrden.clear();
        txtIdServicio.clear();
        txtCantidad.clear();
        txtPrecioAplicado.clear();
        tablaDetalles.getSelectionModel().clearSelection();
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
        }}
    }