/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

/**
 *
 * @author Admin
 */
public class Cerchio extends Forma {
    public double raggio;
    
    public Cerchio(String colore, double raggio){
        super(colore);
        this.raggio = raggio;
    }
    
    @Override
    public double calcolaArea(){
        double area = Math.PI * raggio * raggio;
        double area_round = Math.round(area * 100.0) / 100.0;
        return area_round;
    }
}
