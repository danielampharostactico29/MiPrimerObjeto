/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.danielcatalan.model;

/**
 *
 * @author informatica
 */
public class Gato extends Animal {
    //atributos de clase: nombre y color
    private double largoGarra;
    
    //constructor
    public Gato(){}
      
    
    @Override
       public void hablar(){
            System.out.println("Miau, miau");
       }
}