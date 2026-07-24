/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.model;

/**
 *
 * @author DELL
 */
public class PorHoras extends Empleado {
    private double costoHora;
    private int horasTrabajadas;

    public PorHoras(String id, String nombre, double costoHora, int horasTrabajadas) {
        super(id, nombre);
        this.costoHora = costoHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getCostoHora() {
        return costoHora;
    }

    public void setCostoHora(double costoHora) {
        this.costoHora = costoHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return costoHora * horasTrabajadas;
    }
}
