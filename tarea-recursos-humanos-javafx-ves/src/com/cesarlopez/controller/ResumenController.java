/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

import com.cesarlopez.model.Empleado;
import java.util.ArrayList;

/**
 *
 * @author DELL
 */
public class ResumenController {

    private ArrayList<Empleado> listaEmpleados;

    public ResumenController(ArrayList<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    public double calcularTotalDesembolso() {
        double total = 0.0;
        for (Empleado emp : listaEmpleados) {
            total += emp.calcularSueldo(); 
        }
        return total;
    }
}
