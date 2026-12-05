package org.example.duocexpress.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.duocexpress.dao.EnvioDAOImpl;
import org.example.duocexpress.dao.PersistenciaException;
import org.example.duocexpress.model.Envio;
import org.example.duocexpress.model.Liviano;
import org.example.duocexpress.model.Pesado;

import javax.swing.*;
import java.io.IOException;

public class VistaFormulario {
    @FXML Button btnGuardar;
    @FXML Button btnCancelar;
    @FXML ComboBox<String> cbTipo;
    @FXML ComboBox<String> cbEstado;
    @FXML TextField txtCodigo;
    @FXML TextField txtPeso;
    @FXML TextField txtCostoBase;
    @FXML TextField txtLargo;
    @FXML TextField txtAncho;
    @FXML TextField txtNivelPrioridad;
    @FXML TextField txtCostoPorKg;
    @FXML CheckBox chkRetirableEnTienda;
    @FXML CheckBox chkRequiereMaquina;
    @FXML Label lblMensajeFormulario;

    private final EnvioDAOImpl dao = new EnvioDAOImpl();
    private Envio envioEnEdicion;

    public void edicion(Envio envio){
        this.envioEnEdicion = envio;
        cbTipo.setValue(envio.getTipoEnvio());
        cbTipo.setDisable(true);
        txtCodigo.setText(envio.getCodigo());
        txtCodigo.setDisable(true);
        txtPeso.setText(String.valueOf(envio.getPeso()));
        cbEstado.setValue(envio.getEstado());
        txtCostoBase.setText(String.valueOf(envio.getCostoBase()));
        txtLargo.setText(String.valueOf(envio.getLargo()));
        txtAncho.setText(String.valueOf(envio.getAncho()));

        if (envio instanceof Liviano liviano){
            txtNivelPrioridad.setText(String.valueOf(liviano.getNivelPrioridad()));
            chkRetirableEnTienda.setSelected(liviano.isRetiroEnTienda());
        } else if (envio instanceof Pesado pesado){
            txtCostoPorKg.setText(String.valueOf(pesado.getCostoPorKg()));
            chkRequiereMaquina.setSelected(pesado.isRequiereMaquina());
        }
    }

    @FXML
    public void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList("Liviano", "Pesado"));
        cbEstado.setItems(FXCollections.observableArrayList("En preparacion", "En reparto", "Entregado"));
    }

    @FXML
    public void onTipo(){
        if (cbTipo.getValue().compareToIgnoreCase("Liviano") == 0){
            txtNivelPrioridad.setDisable(false);
            chkRetirableEnTienda.setDisable(false);
            txtCostoPorKg.setDisable(true);
            chkRequiereMaquina.setDisable(true);
            txtNivelPrioridad.setText(null);
            chkRetirableEnTienda.setSelected(false);
            txtCostoPorKg.setText(null);
            chkRequiereMaquina.setSelected(false);
        } else if(cbTipo.getValue().compareToIgnoreCase("Pesado") == 0){
            txtCostoPorKg.setDisable(false);
            chkRequiereMaquina.setDisable(false);
            txtNivelPrioridad.setDisable(true);
            chkRetirableEnTienda.setDisable(true);
            txtNivelPrioridad.setText(null);
            chkRetirableEnTienda.setSelected(false);
            txtCostoPorKg.setText(null);
            chkRequiereMaquina.setSelected(false);
        }
    }

    @FXML
    public void onGuardar(ActionEvent event) throws PersistenciaException, IOException {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            mostrarError("Error: Debe seleccionar un tipo de envio");
            throw new IllegalArgumentException();
        }
        String codigo = txtCodigo.getText();
        if ((codigo.startsWith("EL") && tipo.compareToIgnoreCase("Liviano") == 0) || (codigo.startsWith("EP") && tipo.compareToIgnoreCase("Pesado") == 0)) {
            codigo = txtCodigo.getText();
        } else {
            mostrarError("Error: El codigo debe empezar con EL si es liviano o EP si es pesado");
            throw new IllegalArgumentException();
        }
        double peso = leerDecimal(txtPeso.getText(), "Error: El peso debe ser un numero mayor que cero");
        if (cbTipo.getValue().compareToIgnoreCase("Liviano") == 0){
            if (peso <= 0 || peso > 15){
                mostrarError("Error: El peso debe ser mayor que 0 y menor que 15 kg");
                throw new IllegalArgumentException();
            }
        }else if (cbTipo.getValue().compareToIgnoreCase("Pesado") == 0){
            if (peso < 15){
                mostrarError("Error: El peso debe ser mayor que 15 kg");
                throw new IllegalArgumentException();
            }
        }

        String estado = cbEstado.getValue();
        if (estado == null) {
            mostrarError("Error: Debe seleccionar un Estado valido");
            throw new IllegalArgumentException();
        }
        int costoBase = leerEntero(txtCostoBase.getText(), "Error: El costo base ser un numero mayor o igual a 2500");
        if (costoBase <= 2499) {
            mostrarError("Error: El costo base debe ser mayor o igual a 2500");
            throw new IllegalArgumentException("Error: El costo base debe ser mayor o igual a 2500");
        }
        double largo = leerDecimal(txtLargo.getText(), "Error: El largo debe ser un número mayor que cero");
        if (largo <= 0) {
            mostrarError("Error: El largo debe ser un numero mayor que cero");
            throw new IllegalArgumentException("Error: El largo debe ser un numero mayor que cero");
        }
        double ancho = leerDecimal(txtAncho.getText(), "Error: El ancho debe ser un numero mayor que cero");
        if (ancho <= 0) {
            mostrarError("Error: El ancho debe ser un numero mayor que cero");
            throw new IllegalArgumentException("Error: El ancho debe ser un numero mayor que cero");
        }

        int nivelPrioridad = 0;
        boolean retiroEnTienda = false;

        int costoPorKg = 0;
        boolean requiereMaquinaria = false;

        if (tipo.compareToIgnoreCase("Liviano") == 0) {
            nivelPrioridad = leerEntero(txtNivelPrioridad.getText(), "Error: El nivel de prioridad debe ser un numero entre 0 y 10");
            if (nivelPrioridad < 0 || nivelPrioridad >= 11) {
                mostrarError("Error: El nivel de prioridad debe ser un numero entre 0 y 10");
                throw new IllegalArgumentException("Error: EL nivel de prioridad debe ser un numero entre 0 y 10");
            }
            retiroEnTienda = chkRetirableEnTienda.isSelected();

        } else if (tipo.compareToIgnoreCase("Pesado") == 0) {
            costoPorKg = leerEntero(txtCostoPorKg.getText(), "Error: El costo por KG debe ser un numero mayor que cero");
            if (costoPorKg <= 0) {
                mostrarError("El costo por KG debe ser un numero mayor que cero");
                throw new IllegalArgumentException();
            }
            requiereMaquinaria = chkRequiereMaquina.isSelected();
        }

        if (tipo.compareToIgnoreCase("Liviano") == 0) {
            Envio envio = new Liviano(costoBase, peso, largo, ancho, codigo, estado, nivelPrioridad, retiroEnTienda);
            if (envioEnEdicion != null){
                envio.setId(envioEnEdicion.getId());
                dao.actualizar(envio);
                lblMensajeFormulario.setText("¡Envio Liviano actualizado exitosamente!");
                lblMensajeFormulario.setStyle("-fx-text-fill: #16A34A;");
                limpiarFormulario();
            } else {
                dao.insertar(envio);
                lblMensajeFormulario.setText("¡Envio Liviano registrado exitosamente!");
                lblMensajeFormulario.setStyle("-fx-text-fill: #16A34A;");
                limpiarFormulario();
            }
        } else if (tipo.compareToIgnoreCase("Pesado") == 0) {
            Envio envio = new Pesado(costoBase, peso, largo, ancho, codigo, estado, costoPorKg, requiereMaquinaria);
            if (envioEnEdicion != null){
                envio.setId(envioEnEdicion.getId());
                dao.actualizar(envioEnEdicion);
                lblMensajeFormulario.setText("¡Envio Pesado actualizado exitosamente!");
                lblMensajeFormulario.setStyle("-fx-text-fill: #16A34A;");
                limpiarFormulario();
            } else {
                dao.insertar(envio);
                lblMensajeFormulario.setText("¡Envio Pesado registrado exitosamente!");
                lblMensajeFormulario.setStyle("-fx-text-fill: #16A34A;");
                limpiarFormulario();
            }
        }
        volverVistaPrincipal(event);
    }

    @FXML
    public void onCancelar(ActionEvent event) {
        try {
            volverVistaPrincipal(event);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            mostrarError(mensajeError);
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            mostrarError(mensajeError);
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void mostrarError(String mensaje){
        lblMensajeFormulario.setText(mensaje);
        lblMensajeFormulario.setStyle("-fx-text-fill: #DC2626;");
    }

    private void volverVistaPrincipal(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/duocexpress/Vista-principal.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("DuocExpress - Sistema y gestion de envios");
        stage.show();
    }

    private void limpiarFormulario(){
        cbTipo.setValue(null);
        txtCodigo.clear();
        txtPeso.clear();
        cbEstado.setValue(null);
        txtCostoBase.clear();
        txtLargo.clear();
        txtAncho.clear();
        txtNivelPrioridad.clear();
        chkRetirableEnTienda.setSelected(false);
        txtCostoPorKg.clear();
        chkRequiereMaquina.setSelected(false);
    }
}