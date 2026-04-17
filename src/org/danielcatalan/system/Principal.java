/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.danielcatalan.system;

import org.danielcatalan.model.Gato;
import org.danielcatalan.model.Perro;

/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[]args){
        System.out.println("Hola mundo, este es mi primer objeto (no esta :()");
        //instancia del clase Perro: new
        Perro daniel = new Perro("markitos", "morado");
        
        System.out.println("Nombre: "+daniel.getNombre()+".");
        daniel.setNombre("Daniel");
        System.out.println("Nombre despues del set:"+ daniel.getNombre());
        
        System.out.println("Color: "+ daniel.getColor()+".");
        daniel.setColor("Negro");
        System.out.println("Color despues del set: "+ daniel.getColor());
        
        
      //  Gato kevin = new Gato("kevin", "verde");
        
        //kevin.mauyar();
        daniel.ladrar();
       
       System.out.println("esta vivooooo!");
               
    }
}
