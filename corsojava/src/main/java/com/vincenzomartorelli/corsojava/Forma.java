/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

/**
 *
 * @author Admin
 */
abstract class Forma {
    public String colore;
    
    public Forma(String colore){
        this.colore = colore;
    }
    
    public void mostraColore(){
        System.out.println("Colore: " + colore);
    }
    
    //metodo generico astratto da implementare in ogni sottoclasse
    public abstract double calcolaArea();
}
