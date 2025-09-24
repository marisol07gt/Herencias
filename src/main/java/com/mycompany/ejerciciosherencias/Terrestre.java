/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosherencias;

/**
 *
 * @author M. Tovar
 */
public class Terrestre  extends vehiculo{
    private int numLlantas;

    public Terrestre(String nombre, String tipoDeTransporte, int numLlantas) {
        super(nombre, tipoDeTransporte);
        this.numLlantas = numLlantas;
    }

    @Override
    public void makeNoise() {
        System.out.println("El vehiculo terrestre hace un sonido de motor");
}
}
