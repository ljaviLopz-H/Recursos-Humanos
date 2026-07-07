/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.view;

import com.cesarlopez.controller.ResumenController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 *
 * @author DELL
 */
public class ResumenView extends VBox {

    private TextArea txtAreaEmpleados;
    private Label lblTotalDesembolso;
    private Button btnActualizar;

    private ResumenController controller;

    public ResumenView() {

        this.setSpacing(15);
        this.setPadding(new Insets(20));
        this.setAlignment(Pos.CENTER);

        Label lblTitulo = new Label("Resumen de Nómina - Fin de Mes");
        lblTitulo.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        this.txtAreaEmpleados = new TextArea();
        this.txtAreaEmpleados.setEditable(false);
        this.txtAreaEmpleados.setPrefHeight(250);

        this.lblTotalDesembolso = new Label("Total a desembolsar: Q0.00");
        this.lblTotalDesembolso.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        this.btnActualizar = new Button("Actualizar Reporte");

        this.controller = new ResumenController(txtAreaEmpleados, lblTotalDesembolso);

        this.getChildren().addAll(lblTitulo, txtAreaEmpleados, lblTotalDesembolso, btnActualizar);

        this.btnActualizar.setOnAction(event -> this.controller.mostrarReporteFinDeMes());

        this.controller.mostrarReporteFinDeMes();
    }
}
