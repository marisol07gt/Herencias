/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosherencias;

/**
 *
 * @author M. Tovar
 */
public class Coche extends vehiculo {
    private int numPuertas;
    private String marca;

    public Coche(String nombre, String tipoDeTransporte, int numPuertas, String marca) {
        super(nombre, tipoDeTransporte);
        this.numPuertas = numPuertas;
        this.marca = marca;
    }

    // Métodos específicos de Coche
    public int getNumPuertas() {
        return numPuertas;
    }

    public String getMarca() {
        return marca;
    }
    
   
    @Override
    public void makeNoise() {
        System.out.println("El coche hace ruido de motor");
    }
}