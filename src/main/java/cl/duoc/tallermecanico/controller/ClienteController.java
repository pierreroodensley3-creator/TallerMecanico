package cl.duoc.tallermecanico.controller;

import cl.duoc.tallermecanico.dao.ClienteDAOImpl;
import cl.duoc.tallermecanico.model.Cliente;
import cl.duoc.tallermecanico.repository.TallerRepository;
import cl.duoc.tallermecanico.config.DAOFactory;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import java.io.IOException;

public class ClienteController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;

    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn<Cliente, Number> colId;
    @FXML private TableColumn<Cliente, String> colNombre;
    @FXML private TableColumn<Cliente, String> colApellido;
    @FXML private TableColumn<Cliente, String> colTelefono;
    @FXML private TableColumn<Cliente, String> colCorreo;

    private TallerRepository repository;

    @FXML
    public void initialize() {
        repository = DAOFactory.crearRepository();

        configurarTabla();
        cargarClientes();
    }

    private void configurarTabla() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdCliente()));

        colNombre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNombre()));

        colApellido.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getApellido()));

        colTelefono.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getTelefono()));

        colCorreo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getCorreo()));
    }

    private void cargarClientes() {
        tablaClientes.setItems(
                FXCollections.observableArrayList(repository.obtenerClientes())
        );
    }

    @FXML
    private void guardarCliente() {
        Cliente cliente = new Cliente(
                txtNombre.getText(),
                txtApellido.getText(),
                txtTelefono.getText(),
                txtCorreo.getText()
        );

        if (repository.insertarCliente(cliente)) {
            cargarClientes();
            limpiarCampos();
        }
    }

    @FXML
    private void actualizarCliente() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un cliente.");
            return;
        }

        seleccionado.setNombre(txtNombre.getText());
        seleccionado.setApellido(txtApellido.getText());
        seleccionado.setTelefono(txtTelefono.getText());
        seleccionado.setCorreo(txtCorreo.getText());

        if (repository.actualizarCliente(seleccionado)) {
            cargarClientes();
            limpiarCampos();
        }
    }

    @FXML
    private void eliminarCliente() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Selecciona un cliente.");
            return;
        }

        if (repository.eliminarCliente(seleccionado.getIdCliente())) {
            cargarClientes();
            limpiarCampos();
        }
    }

    @FXML
    private void limpiarCampos() {
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        tablaClientes.getSelectionModel().clearSelection();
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
    }    }