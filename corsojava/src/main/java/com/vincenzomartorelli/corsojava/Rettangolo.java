/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

/**
 *
 * @author Admin
 */
public class Rettangolo extends Forma {
    public double base;
    public double altezza;
    
    public Rettangolo(String colore, double base, double altezza){
        super(colore);
        this.base = base;
        this.altezza = altezza;
    }
    
    @Override
    public double calcolaArea(){

        return base * altezza;
    }
    
    public double perimetro(){
        
        return (base+altezza)*2;
    }
}
