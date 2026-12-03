package org.example.duocexpress.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.duocexpress.dao.EnvioDAOImpl;
import org.example.duocexpress.dao.PersistenciaException;
import org.example.duocexpress.model.Envio;
import java.io.IOException;

public class VistaPrincipal {
    @FXML private TableView<Envio> tabla;
    @FXML private TableColumn<Envio, Integer> colId;
    @FXML private TableColumn<Envio, String> colTipoEnvio;
    @FXML private TableColumn<Envio, String> colCodigo;
    @FXML private TableColumn<Envio, Double> colPeso;
    @FXML private TableColumn<Envio, String> colEstado;
    @FXML private TableColumn<Envio, Integer> colCosto;
    @FXML private Label lblMensajePrincipal;
    @FXML private Button btnLimpiarSeleccion;
    @FXML private Button btnAgregar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    private final EnvioDAOImpl dao = new EnvioDAOImpl();
    private final ObservableList<Envio> listaObersvable = FXCollections.observableArrayList();

    @FXML
    public void initialize() throws PersistenciaException {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTipoEnvio.setCellValueFactory(new PropertyValueFactory<>("tipoEnvio"));
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));
        cargarDatos();
    }

    public void cargarDatos() throws PersistenciaException {
        listaObersvable.setAll(dao.obtenerTodos());
        tabla.setItems(listaObersvable);
    }

    @FXML
    private void onAgregar(ActionEvent event) throws PersistenciaException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/duocexpress/Vista-formulario.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Registrar nuevo envio");
            stage.show();
            VistaFormulario vistaFormulario = loader.getController();
            vistaFormulario.btnGuardar.setText("Registrar envio");

        } catch (IOException e){
            e.printStackTrace();
        }
        cargarDatos();
    }

    @FXML
    private void onEditar(ActionEvent event){
        try {
            Envio envioSeleccinoado = tabla.getSelectionModel().getSelectedItem();
            if (envioSeleccinoado == null){
                lblMensajePrincipal.setText("Error: Para editar un envio debe seleccinar el envio desde la tabla.");
                lblMensajePrincipal.setStyle("-fx-text-fill: #DC2626;");
            } else {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/duocexpress/Vista-formulario.fxml"));
                Parent root = loader.load();
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Edidar Envio");
                stage.show();
                VistaFormulario vistaFormulario = loader.getController();
                vistaFormulario.edicion(envioSeleccinoado);
                vistaFormulario.btnGuardar.setText("Guardar cambios");

            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    @FXML
    private void onEliminar(ActionEvent event) throws PersistenciaException{
        Envio envioSeleccionado = tabla.getSelectionModel().getSelectedItem();
        if (envioSeleccionado == null){
            lblMensajePrincipal.setText("Error: Para eliminar un envio debe seleccionar el envio desde la tabla.");
            lblMensajePrincipal.setStyle("-fx-text-fill: #DC2626;");
        } else {
            dao.eliminar(envioSeleccionado.getId());
            lblMensajePrincipal.setText("¡Envio eliminado correctamente!");
            lblMensajePrincipal.setStyle("-fx-text-fill: #16A34A;");
            cargarDatos();
        }
    }

    @FXML
    private void onLimpiarSeleccion(){
        tabla.getSelectionModel().select(null);
    }
}