/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.system;

import com.cesarlopez.view.VistaPrincipalView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author DELL
 */
public class Principal extends Application {

    @Override
    public void start(Stage escenarioPrincipal) {

        VistaPrincipalView root = new VistaPrincipalView();

        Scene escena = new Scene(root, 500, 500);

        escenarioPrincipal.setTitle("Sistema de Nómina y Recursos Humanos");
        escenarioPrincipal.setScene(escena);

        escenarioPrincipal.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}
