/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

/**
 *
 * @author Admin
 */
abstract class Animale {
    public String nome;
    
    public Animale(String nome){
        this.nome = nome;
    }
    
    public void mangia(){
        System.out.println(nome + " sta mangiando!");
    }
    
    public void dormi(){
        System.out.println(nome + " sta dormendo!");
    }
}
