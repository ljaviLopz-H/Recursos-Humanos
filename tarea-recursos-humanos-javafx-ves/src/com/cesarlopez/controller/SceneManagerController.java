/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

import com.cesarlopez.view.VistaPrincipalView;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author DELL
 */

public class SceneManagerController {

    private static Stage escenarioPrincipal;

    public static void setEscenarioPrincipal(Stage stage) {
        escenarioPrincipal = stage;
    }

    public static void cargarVistaPrincipal() {
        if (escenarioPrincipal != null) {
            VistaPrincipalView vista = new VistaPrincipalView();
            Scene scene = new Scene(vista, 500, 450);

            escenarioPrincipal.setTitle("Sistema de Gestión de Nómina");
            escenarioPrincipal.setScene(scene);
            escenarioPrincipal.show();
        }
    }
}
