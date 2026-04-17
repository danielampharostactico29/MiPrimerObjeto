/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.danielcatalan.model;

/**
 *
 * @author informatica
 */
public class Animal {
    //atributos de clase
    private String Nombre;
    private String Color;
    private int Edad;
    private double Peso;
    private double Altura;
    
    //metodo
    public void hablar(){
        System.out.println("EL animal emite sonido");
        
    }
    public String getNombre(){
        return this.Nombre;
    }
    public void setColor(String Color){
        this.Color = Color;
    }
    public double getAltura(){
        return this.Altura;
    }
    public void setAltura(double altura){
        this.Altura = altura;
    }
    
    public int getEdad(){
        return this.Edad;
    }
    public void setEdad(int edad){
        this.Edad = edad;
    }
    public double getPeso(){
        return this.Peso;
    }
    public void setPeso(double peso){
        this.Peso = peso;
    }
}
