/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.model;

/**
 *
 * @author DELL
 */
public class Asalariado extends Empleado {

    private double sueldoFijoMensual;

    public Asalariado() {
        super();
    }

    public Asalariado(double sueldoFijoMensual, String nombres, String apellidos) {
        super(nombres, apellidos);
        this.sueldoFijoMensual = sueldoFijoMensual;
    }

    public double getSueldoFijoMensual() {
        return sueldoFijoMensual;
    }

    public void setSueldoFijoMensual(double sueldoFijoMensual) {
        this.sueldoFijoMensual = sueldoFijoMensual;
    }

    @Override
    public double calcularSueldo() {
        return this.sueldoFijoMensual;
    }

    @Override
    public String toString() {
        return "Asalariado";
    }
}
