/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosherencias;

/**
 *
 * @author M. Tovar
 */
public class vehiculo {
    private String nombre;
    private String tipoDeTransporte;

    public vehiculo(String nombre, String tipoDeTransporte) {
        this.nombre = nombre;
        this.tipoDeTransporte = tipoDeTransporte;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDeTransporte() {
        return tipoDeTransporte;
    }

    public void setTipoDeTransporte(String tipoDeTransporte) {
        this.tipoDeTransporte = tipoDeTransporte;
    }

    public void makeNoise() {
        System.out.println(" sonido generico.");
    }

    public void acelerar() {
        System.out.println("El vehiculo esta acelerando");
    }
}