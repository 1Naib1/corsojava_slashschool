<<<<<<< HEAD
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;

/**
 *
 * @author Admin
 */
public class Utility {
    
    public static String urlJDBC = "jdbc:mysql://localhost:3306/corsojava";
    public static String user = "root";
    public static String pwd = "!1987Skyrim";
    public static Connection conn = null;    
    
    public static String formattaITA(Double valore){
        String valoreITA = String.format(Locale.ITALY, "%,.2f", valore);
        return valoreITA;
    }
    
     public static double calcolaSconto(double prezzo, int sconto){
        double prezzo_scontato = prezzo - ((prezzo / 100) * sconto);
        return prezzo_scontato;
    } 
     
    //calcoliamo eta prendendo dataoggi e confrontandola con datanascita passata come parametro e ritornare eta'
    public static Integer calcolaEta(String datanascita){
        
        System.out.println("Data Nascita Parametro: " + datanascita);
        //datanascita 20/03/1974
        String annonascita = datanascita.substring(6, 10);
        String mesenascita = datanascita.substring(3, 5);
        String giornonascita = datanascita.substring(0, 2);
        //formato per il LocalDate 1974-03-20
        String datanascitaLD = annonascita + "-" + mesenascita + "-" + giornonascita;
        
        LocalDate data_nascita = LocalDate.parse(datanascitaLD);
        System.out.println("Data Nascita LocalDate: " + data_nascita.toString());
        
        //prendiamo la data di oggi con anno mese e giorno
        LocalDate data_oggi = LocalDate.now();
        System.out.println("Data Oggi: " + data_oggi.toString());
        
        Period durata = Period.between(data_nascita, data_oggi);
        
        Integer eta = durata.getYears();
        return eta;
    }
    
    public static void connessioneMySql(){
        try{
            conn = DriverManager.getConnection(Utility.urlJDBC, Utility.user, Utility.pwd);
            System.out.println("Connessione a mysql ok!");
        }
        catch(SQLException ex){
            System.err.println("Errore di connessione mysql: " + ex.getMessage());
        }
    }
    
}
=======
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vincenzomartorelli.corsojava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;

/**
 *
 * @author Admin
 */
public class Utility {
    
    public static String urlJDBC = "jdbc:mysql://localhost:3306/corsojava";
    public static String user = "root";
    public static String pwd = "!1987Skyrim";
    public static Connection conn = null;    
    
    public static String formattaITA(Double valore){
        String valoreITA = String.format(Locale.ITALY, "%,.2f", valore);
        return valoreITA;
    }
    
     public static double calcolaSconto(double prezzo, int sconto){
        double prezzo_scontato = prezzo - ((prezzo / 100) * sconto);
        return prezzo_scontato;
    }
     
    //calcoliamo eta prendendo dataoggi e confrontandola con datanascita passata come parametro e ritornare eta'
    public static Integer calcolaEta(String datanascita){
        
        System.out.println("Data Nascita Parametro: " + datanascita);
        //datanascita 20/03/1974
        String annonascita = datanascita.substring(6, 10);
        String mesenascita = datanascita.substring(3, 5);
        String giornonascita = datanascita.substring(0, 2);
        //formato per il LocalDate 1974-03-20
        String datanascitaLD = annonascita + "-" + mesenascita + "-" + giornonascita;
        
        LocalDate data_nascita = LocalDate.parse(datanascitaLD);
        System.out.println("Data Nascita LocalDate: " + data_nascita.toString());
        
        //prendiamo la data di oggi con anno mese e giorno
        LocalDate data_oggi = LocalDate.now();
        System.out.println("Data Oggi: " + data_oggi.toString());
        
        Period durata = Period.between(data_nascita, data_oggi);
        
        Integer eta = durata.getYears();
        return eta;
    }
    
    public static void connessioneMySql(){
        try{
            conn = DriverManager.getConnection(Utility.urlJDBC, Utility.user, Utility.pwd);
            System.out.println("Connessione a mysql ok!");
        }
        catch(SQLException ex){
            System.err.println("Errore di connessione mysql: " + ex.getMessage());
        }
    }
    
}
>>>>>>> origin/main
