/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

/**
 *
 * @author Admin
 */
public class Cane extends Animale {   //ereditarietà
    
    public Cane(String nome){
        super(nome);
    }
    
    public void abbaia(){
        System.out.println(nome + " sta abbaiando!");
    }
    
    @Override
    public void mangia(){
        System.out.println(nome + " mangia delle crocchette!");
    }
}
