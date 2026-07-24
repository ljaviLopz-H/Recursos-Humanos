/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.system;

import javafx.application.Application;
import javafx.stage.Stage;
import com.cesarlopez.controller.SceneManagerController;

/**
 *
 * @author DELL
 */
public class Principal extends Application {

    @Override
    public void start(Stage primaryStage) {
        
        SceneManagerController.setEscenarioPrincipal(primaryStage);

        
        SceneManagerController.cargarVistaPrincipal();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
