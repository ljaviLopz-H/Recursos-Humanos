/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.view;

import com.cesarlopez.controller.RegistroController;
import com.cesarlopez.controller.ResumenController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

/**
 *
 * @author DELL
 */
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import com.cesarlopez.model.Empleado;
import java.util.ArrayList;

public class VistaPrincipalView extends TabPane {

    
    private ArrayList<Empleado> listaEmpleados = new ArrayList<>();
    private ObservableList<Empleado> observableLista = FXCollections.observableArrayList();

    
    private RegistroController registroController;
    private ResumenController resumenController;

    public VistaPrincipalView() {
       
        this.registroController = new RegistroController(listaEmpleados, observableLista);
        this.resumenController = new ResumenController(listaEmpleados);

       
        Tab tabRegistro = new Tab("Registro");
        tabRegistro.setClosable(false);

        VBox layoutRegistro = new VBox(10);
        layoutRegistro.setPadding(new Insets(15));

        ComboBox<String> comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll("Asalariado", "Por Horas", "Comisionista");
        comboTipo.setValue("Asalariado");

        TextField txtId = new TextField();
        TextField txtNombre = new TextField();
        TextField txtCampo1 = new TextField();
        TextField txtCampo2 = new TextField();

        Label lblCampo1 = new Label("Sueldo Fijo Mensual:");
        Label lblCampo2 = new Label();

        
        lblCampo2.setVisible(false);
        txtCampo2.setVisible(false);

       
        comboTipo.setOnAction(e -> {
            String seleccion = comboTipo.getValue();

            if ("Asalariado".equals(seleccion)) {
                lblCampo1.setText("Sueldo Fijo Mensual:");
                lblCampo1.setVisible(true);
                txtCampo1.setVisible(true);

                lblCampo2.setVisible(false);
                txtCampo2.setVisible(false);

            } else if ("Por Horas".equals(seleccion)) {
                lblCampo1.setText("Costo Hora:");
                lblCampo1.setVisible(true);
                txtCampo1.setVisible(true);

                lblCampo2.setText("Horas Trabajadas:");
                lblCampo2.setVisible(true);
                txtCampo2.setVisible(true);

            } else if ("Comisionista".equals(seleccion)) {
                lblCampo1.setText("Ventas Totales:");
                lblCampo1.setVisible(true);
                txtCampo1.setVisible(true);

                lblCampo2.setText("Porcentaje Comisión (%):");
                lblCampo2.setVisible(true);
                txtCampo2.setVisible(true);
            }
        });

        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Tipo Empleado:"), 0, 0);
        grid.add(comboTipo, 1, 0);

        grid.add(new Label("ID:"), 0, 1);
        grid.add(txtId, 1, 1);

        grid.add(new Label("Nombre:"), 0, 2);
        grid.add(txtNombre, 1, 2);

        grid.add(lblCampo1, 0, 3);
        grid.add(txtCampo1, 1, 3);

        grid.add(lblCampo2, 0, 4);
        grid.add(txtCampo2, 1, 4);

        Button btnGuardar = new Button("Guardar Empleado");

       
        btnGuardar.setOnAction(e -> {
            boolean exito = registroController.guardarEmpleado(
                comboTipo.getValue(),
                txtId.getText(),
                txtNombre.getText(),
                txtCampo1.getText(),
                txtCampo2.getText()
            );

            if (exito) {
                txtId.clear();
                txtNombre.clear();
                txtCampo1.clear();
                txtCampo2.clear();
            }
        });

        layoutRegistro.getChildren().addAll(grid, btnGuardar);
        tabRegistro.setContent(layoutRegistro);

      
        Tab tabResumen = new Tab("Resumen");
        tabResumen.setClosable(false);

        VBox layoutResumen = new VBox(10);
        layoutResumen.setPadding(new Insets(15));

        ListView<Empleado> listView = new ListView<>(observableLista);

        Button btnCalcularTotal = new Button("Calcular Total Desembolso");
        Label lblTotal = new Label("Total Desembolso: Q.0.00");

        
        btnCalcularTotal.setOnAction(e -> {
            double total = resumenController.calcularTotalDesembolso();
            lblTotal.setText("Total Desembolso: Q." + String.format("%.2f", total));
        });

        layoutResumen.getChildren().addAll(new Label("Lista de Empleados Registrados:"), listView, btnCalcularTotal, lblTotal);
        tabResumen.setContent(layoutResumen);

      
        this.getTabs().addAll(tabRegistro, tabResumen);
    }
}
