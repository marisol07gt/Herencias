/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciosherencias;

/**
 *
 * @author M. Tovar
 */
public class EjerciciosHerencias {

    public static void main(String[] args) {
         // Creamos una instancia de la clase Coche
        Coche miCoche = new Coche("Nissan ", "Personas", 4, "Nissan");
        System.out.println("Vehiculo: " + miCoche.getNombre());
        System.out.println("Tipo de transporte: " + miCoche.getTipoDeTransporte());
        miCoche.acelerar();
        miCoche.makeNoise();
        
        

        // Creamos una instancia de la clase Acuatico
        Acuatico miBarco = new Acuatico("Soledad", " carga", "Barco");
        System.out.println("Vehiculo: " + miBarco.getNombre());
        System.out.println("Tipo de transporte: " + miBarco.getTipoDeTransporte());
        miBarco.navegar();
        miBarco.makeNoise();
        
        
    }
}
