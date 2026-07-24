/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

import com.cesarlopez.model.Asalariado;
import com.cesarlopez.model.Comisionista;
import com.cesarlopez.model.PorHoras;

/**
 *
 * @author DELL
 */
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import com.cesarlopez.model.*;

import java.util.ArrayList;

public class RegistroController {

    private ArrayList<Empleado> listaEmpleados;
    private ObservableList<Empleado> observableLista;

    public RegistroController(ArrayList<Empleado> listaEmpleados, ObservableList<Empleado> observableLista) {
        this.listaEmpleados = listaEmpleados;
        this.observableLista = observableLista;
    }

    public boolean guardarEmpleado(String tipo, String id, String nombre, String campo1Text, String campo2Text) {
        if (id.trim().isEmpty() || nombre.trim().isEmpty()) {
            mostrarAlerta("Campos requeridos", "Por favor ingresa ID y Nombre.");
            return false;
        }

        try {
            if ("Asalariado".equals(tipo)) {
                double sueldo = Double.parseDouble(campo1Text);
                listaEmpleados.add(new Asalariado(id, nombre, sueldo));

            } else if ("Por Horas".equals(tipo)) {
                double costo = Double.parseDouble(campo1Text);
                int horas = Integer.parseInt(campo2Text);
                listaEmpleados.add(new PorHoras(id, nombre, costo, horas));

            } else if ("Comisionista".equals(tipo)) {
                double ventas = Double.parseDouble(campo1Text);
                double porcentaje = Double.parseDouble(campo2Text);
                listaEmpleados.add(new Comisionista(id, nombre, ventas, porcentaje));
            }

            observableLista.setAll(listaEmpleados);
            mostrarAlerta("Éxito", "Empleado registrado correctamente.");
            return true;

        } catch (NumberFormatException e) {
            mostrarAlerta("Error de formato", "Ingresa datos numéricos válidos.");
            return false;
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
