/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

import com.cesarlopez.model.Empleado;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import java.util.List;

/**
 *
 * @author DELL
 */
public class ResumenController {

    
    private TextArea txtAreaEmpleados;
    private Label lblTotalDesembolso;

   
    public ResumenController(TextArea txtAreaEmpleados, Label lblTotalDesembolso) {
        this.txtAreaEmpleados = txtAreaEmpleados;
        this.lblTotalDesembolso = lblTotalDesembolso;
    }

    
    public void mostrarReporteFinDeMes() {
        
        List<Empleado> lista = SceneManagerController.getListaEmpleados();
        
        
        txtAreaEmpleados.clear();

        if (lista.isEmpty()) {
            txtAreaEmpleados.setText("No hay empleados registrados en este mes.");
            lblTotalDesembolso.setText("Total a desembolsar: Q0.00");
            return;
        }

        
        String reporte = "--- LISTA DE EMPLEADOS (NÓMINA FIN DE MES) ---\n\n";
        
        for (Empleado emp : lista) {
            reporte += emp.obtenerDatos() + "\n"
                    + "Contrato: " + emp.toString() + "\n"
                    + "Sueldo a pagar: Q" + String.format("%.2f", emp.calcularSueldo()) + "\n"
                    + "----------------------------------------\n";
        }

        
        txtAreaEmpleados.setText(reporte);

        
        double totalDesembolso = SceneManagerController.calcularTotalDesembolso();
        lblTotalDesembolso.setText("Total a desembolsar: Q" + String.format("%.2f", totalDesembolso));
    }
}
