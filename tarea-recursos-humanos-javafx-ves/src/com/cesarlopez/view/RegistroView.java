/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.view;

import com.cesarlopez.controller.RegistroController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 *
 * @author DELL
 */
public class RegistroView extends GridPane {

    private Label lblMensajeExito;
    private TextField txtNombres;
    private TextField txtApellidos;
    private ComboBox<String> cmbTipoEmpleado;

    private TextField txtSueldoFijo;
    private TextField txtCostoHora;
    private TextField txtHorasTrabajadas;
    private TextField txtVentasTotales;
    private TextField txtPorcentajeComision;

    private Button btnGuardar;
    private Button btnLimpiar;

    private RegistroController controller;

    public RegistroView() {

        this.setAlignment(Pos.CENTER);
        this.setHgap(10);
        this.setVgap(10);
        this.setPadding(new Insets(20));

        this.txtNombres = new TextField();
        this.txtApellidos = new TextField();
        this.cmbTipoEmpleado = new ComboBox<>();

        this.txtSueldoFijo = new TextField();
        this.txtCostoHora = new TextField();
        this.txtHorasTrabajadas = new TextField();
        this.txtVentasTotales = new TextField();
        this.txtPorcentajeComision = new TextField();

        this.btnGuardar = new Button("Guardar");
        this.btnLimpiar = new Button("Limpiar");

        this.controller = new RegistroController(
                txtNombres, txtApellidos, cmbTipoEmpleado,
                txtSueldoFijo, txtCostoHora, txtHorasTrabajadas,
                txtVentasTotales, txtPorcentajeComision
        );

        this.crearFormulario();

        this.lblMensajeExito = new Label("");
        this.lblMensajeExito.setStyle("-fx-text-fill: #2ecc71; -fx-font-weight: bold; -fx-font-size: 14px;");

        this.add(lblMensajeExito, 0, 9, 2, 1);
        GridPane.setHalignment(lblMensajeExito, javafx.geometry.HPos.CENTER);
        this.btnGuardar.setOnAction(event -> this.controller.guardarEmpleado());
        this.btnLimpiar.setOnAction(event -> this.controller.limpiarCampos());

        this.cmbTipoEmpleado.setOnAction(event -> this.actualizarVisibilidadCampos());

        this.actualizarVisibilidadCampos();
    }

    private void crearFormulario() {

        this.add(new Label("Seleccione el tipo de contrato:"), 0, 0);
        this.add(cmbTipoEmpleado, 1, 0);

        this.add(new Label("Nombres:"), 0, 1);
        this.add(txtNombres, 1, 1);

        this.add(new Label("Apellidos:"), 0, 2);
        this.add(txtApellidos, 1, 2);

        this.add(new Label("Sueldo Fijo Mensual:"), 0, 3);
        this.add(txtSueldoFijo, 1, 3);

        this.add(new Label("Costo por Hora:"), 0, 4);
        this.add(txtCostoHora, 1, 4);

        this.add(new Label("Horas Trabajadas:"), 0, 5);
        this.add(txtHorasTrabajadas, 1, 5);

        this.add(new Label("Ventas Totales:"), 0, 6);
        this.add(txtVentasTotales, 1, 6);

        this.add(new Label("Porcentaje Comisión (%):"), 0, 7);
        this.add(txtPorcentajeComision, 1, 7);

        HBox panelBotones = new HBox(10, btnGuardar, btnLimpiar);
        panelBotones.setAlignment(Pos.CENTER);
        this.add(panelBotones, 0, 8, 2, 1); // Ocupa 2 columnas de ancho
    }

    private void actualizarVisibilidadCampos() {
        String seleccion = cmbTipoEmpleado.getValue();

        txtSueldoFijo.setDisable(true);
        txtCostoHora.setDisable(true);
        txtHorasTrabajadas.setDisable(true);
        txtVentasTotales.setDisable(true);
        txtPorcentajeComision.setDisable(true);

        if (seleccion == null) {
            return;
        }

        switch (seleccion) {
            case "Asalariado":
                txtSueldoFijo.setDisable(false);
                break;
            case "Por Horas":
                txtCostoHora.setDisable(false);
                txtHorasTrabajadas.setDisable(false);
                break;
            case "Comisionista":
                txtVentasTotales.setDisable(false);
                txtPorcentajeComision.setDisable(false);
                break;
        }
    }
}
