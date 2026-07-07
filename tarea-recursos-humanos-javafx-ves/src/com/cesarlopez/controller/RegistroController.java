/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

import com.cesarlopez.model.Asalariado;
import com.cesarlopez.model.Comisionista;
import com.cesarlopez.model.PorHoras;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 *
 * @author DELL
 */
public class RegistroController {

    private TextField txtNombres;
    private TextField txtApellidos;
    private ComboBox<String> cmbTipoEmpleado;

    private TextField txtSueldoFijo;
    private TextField txtCostoHora;
    private TextField txtHorasTrabajadas;
    private TextField txtVentasTotales;
    private TextField txtPorcentajeComision;

    public RegistroController(TextField txtNombres, TextField txtApellidos, ComboBox<String> cmbTipoEmpleado,
            TextField txtSueldoFijo, TextField txtCostoHora, TextField txtHorasTrabajadas,
            TextField txtVentasTotales, TextField txtPorcentajeComision) {

        this.txtNombres = txtNombres;
        this.txtApellidos = txtApellidos;
        this.cmbTipoEmpleado = cmbTipoEmpleado;
        this.txtSueldoFijo = txtSueldoFijo;
        this.txtCostoHora = txtCostoHora;
        this.txtHorasTrabajadas = txtHorasTrabajadas;
        this.txtVentasTotales = txtVentasTotales;
        this.txtPorcentajeComision = txtPorcentajeComision;

        this.inicializarCombo();
    }

    private void inicializarCombo() {
        if (this.cmbTipoEmpleado != null) {
            this.cmbTipoEmpleado.getItems().addAll("Asalariado", "Por Horas", "Comisionista");
        }
    }

    public void guardarEmpleado() {
        String nombres = this.txtNombres.getText();
        String apellidos = this.txtApellidos.getText();
        String tipo = this.cmbTipoEmpleado.getValue();

        if (tipo == null || nombres.isEmpty() || apellidos.isEmpty()) {
            System.out.println("Por favor llena los campos básicos.");
            return;
        }

        switch (tipo) {
            case "Asalariado":
                double sueldoFijo = Double.parseDouble(this.txtSueldoFijo.getText());
                Asalariado nuevoAsalariado = new Asalariado(sueldoFijo, nombres, apellidos);
                SceneManagerController.agregarEmpleado(nuevoAsalariado);
                break;

            case "Por Horas":
                double costoHora = Double.parseDouble(this.txtCostoHora.getText());
                int horas = Integer.parseInt(this.txtHorasTrabajadas.getText());
                PorHoras nuevoPorHoras = new PorHoras(costoHora, horas, nombres, apellidos);
                SceneManagerController.agregarEmpleado(nuevoPorHoras);
                break;

            case "Comisionista":
                double ventas = Double.parseDouble(this.txtVentasTotales.getText());
                double comision = Double.parseDouble(this.txtPorcentajeComision.getText()) / 100.0;
                Comisionista nuevoComisionista = new Comisionista(ventas, comision, nombres, apellidos);
                SceneManagerController.agregarEmpleado(nuevoComisionista);
                break;
        }

        this.limpiarCampos();
        
    }

    public void limpiarCampos() {
        this.txtNombres.clear();
        this.txtApellidos.clear();
        this.txtSueldoFijo.clear();
        this.txtCostoHora.clear();
        this.txtHorasTrabajadas.clear();
        this.txtVentasTotales.clear();
        this.txtPorcentajeComision.clear();
        this.cmbTipoEmpleado.setValue(null);
    }
}
