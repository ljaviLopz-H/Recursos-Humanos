/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

/**
 *
 * @author DELL
 */
public class VistaPrincipalView extends BorderPane {

    private Button btnIrRegistro;
    private Button btnIrResumen;
    private HBox barraNavegacion;

    public VistaPrincipalView() {

        this.btnIrRegistro = new Button("Registro");
        this.btnIrResumen = new Button("Resumen");

        this.btnIrRegistro.setPrefWidth(100);
        this.btnIrResumen.setPrefWidth(100);

        this.barraNavegacion = new HBox(10, btnIrRegistro, btnIrResumen);
        this.barraNavegacion.setPadding(new Insets(10));
        this.barraNavegacion.setAlignment(Pos.CENTER);
        this.barraNavegacion.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #cccccc; -fx-border-width: 0 0 1 0;");

        this.setTop(barraNavegacion);

        this.btnIrRegistro.setOnAction(event -> {
            this.setCenter(new RegistroView());
        });

        this.btnIrResumen.setOnAction(event -> {
            this.setCenter(new ResumenView());
        });

        this.setCenter(new RegistroView());
    }
}
