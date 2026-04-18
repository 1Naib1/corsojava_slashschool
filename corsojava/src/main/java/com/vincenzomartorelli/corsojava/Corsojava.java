package com.vincenzomartorelli.corsojava;

import java.util.*;
import java.time.*;
//import com.vincenzomartorelli.utilityjava;
/**
 *
 * @author Vincenzo
 * @data 07.03.2026
 * @aggiornato 14.03.2026
 */
public class Corsojava {

    public static Scanner scan = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        // chiediamo all'utente di inserire la data di nascita
        System.out.println("Inserisci la tua data di nascita (gg/mm/aaaa)");
        String datanascita = scan.nextLine();
        
        Integer etaPersona = Utility.calcolaEta(datanascita);
        System.out.println("Eta': " + etaPersona + " anni");
        
        stampaScontrino();
        
        
    }
    
    public static void stampaScontrino(){
        
        int qta = 3;                    //intero
        double prezzo = 49.99;          //double = intero + decimale
        Double totale = prezzo * qta;   
        String indirizzo = "via mario rossi 123/b, l'aquila italia";
        Boolean eValido = true;         //Boolean o boolean
        
        //1a di 2 - OPERAZIONI-STRUTTURE CONDIZIONALI
        if(qta != 4){ //obbligatoria, se ce necessita di farla         //operatori condizionali sono: < <= > >= == !=
            //faccio qualcosa
            if(totale > prezzo){
                
            }
        }
        else if(qta > 2 || prezzo < 30){  //opzionale e puo essere multipla              //&& => AND o E, || => OR o O
            //faccio qualcosaltro
        }
        else{ //non obbligatoria
            //faccio altro
        }

        //esercizio 1
        //1. se la qta > 3, fare uno sconto del 10%
        //2. se la qta < 3 e il prezzo < 50, fare uno sconto del 5%
        //3. creare le variabili per sconto, prezzo_scontato e totale_scontato
        //4. stampare seguito dello scontrino già fatto con le variabili nuove
        int sconto = 0;                 //int o Integer
        double prezzo_scontato = 0;     //double o Double
        double totale_scontato = 0;
        
        if(qta > 3){
            sconto = 10; 
        }
        else if(qta < 3 && prezzo < 50){
            sconto = 5;
        }
        prezzo_scontato = Utility.calcolaSconto(prezzo, sconto);
        totale_scontato = prezzo_scontato * qta;
        
        System.out.println("-----SCONTRINO------");
        System.out.println("qta: " + qta);
        System.out.println("prezzo: " + Utility.formattaITA(prezzo) + " euro");         //chiamiamo un metodo della classe utility nello stesso package
        if(sconto != 0){
        System.out.println("sconto: " + sconto + " %");
        System.out.println("prezzo scontato: " + prezzo_scontato + " euro");
        }
        System.out.println("totale: " + Utility.formattaITA(totale) + " euro");
        if(sconto != 0){
                System.out.println("totale scontato: " + totale_scontato + " euro");
        }
    }
      
}
