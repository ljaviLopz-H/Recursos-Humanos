/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

/**
 *
 * @author DELL
 */
import com.cesarlopez.model.Empleado;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author STEPHRYS
 */
public class SceneManagerController {

    private static final List<Empleado> listaEmpleados = new ArrayList<>();

    public static void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
    }

    public static List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public static double calcularTotalDesembolso() {
        double total = 0;
        for (Empleado emp : listaEmpleados) {
            total += emp.calcularSueldo();
        }
        return total;
    }
}
