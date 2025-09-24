/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosherencias;

/**
 *
 * @author M. Tovar
 */
public class Acuatico extends vehiculo{
private String tipo;

    public Acuatico(String nombre, String tipoDeTransporte, String tipo) {
        super(nombre, tipoDeTransporte);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    @Override
    public void makeNoise() {
        System.out.println("El vehiculo acuatico hace un sonido de bocina");
    }
    
    public void navegar() {
        System.out.println(getNombre() + "  navega en el agua");

    
    
}
}

