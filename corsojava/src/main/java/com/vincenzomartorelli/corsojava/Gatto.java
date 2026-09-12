/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

/**
 *
 * @author Admin
 */
public class Gatto extends Animale {
        
    public Gatto(String nome){
        super(nome);
    }
    
    public void miagola(){
        System.out.println(nome + " sta miagolando!");
    }
    
    @Override
    public void mangia(){
        System.out.println(nome + " mangia il tonno!");
    }
    
    @Override
    public void dormi(){
        System.out.println(nome + " sta dormendo sul cuscino");
    }
}
