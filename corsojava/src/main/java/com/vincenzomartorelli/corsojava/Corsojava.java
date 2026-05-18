package com.vincenzomartorelli.corsojava;

import java.sql.DriverManager;
import java.util.*;
import java.time.*;
import java.sql.*;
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
        
        Utility.connessioneMySql();
        
        //etaPersona();
        //stampaScontrino();
        //esempiConnessioneMysql();
        inserisciUtenti();
        
        //FATTO - 1. creare un metodo nuovo dopo dentro mettiamo tutto ciò che concerne java e mysql
        //FATTO - 2. lo chiamiamo nel main
        //FATTO - 3. commetiamo momentaneamente stampaScontrino
    }
    public static void etaPersona(){
            // chiediamo all'utente di inserire la data di nascita
        System.out.println("Inserisci la tua data di nascita (gg/mm/aaaa)");
        String datanascita = scan.nextLine();
        
        Integer etaPersona = Utility.calcolaEta(datanascita);
        System.out.println("Eta': " + etaPersona + " anni");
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
        
        ////2a di 2 - OPERAZIONI-STRUTTURE CONDIZIONALI
        
        switch(indirizzo){ //5
            case "3":
                //faccio qualcosa
                qta = qta * 3;
                break;
            case "5":
                //altro
                qta = qta + 5;
                break;
            default:
                //questo equivale all'else del if
                qta = 0;
                break;
        }
        
        //ARRAY (o Vettori)
        String[] mele = {"Mela Rossa", "Mela Gialla", "Mela Verde"}; 
        //String m = mele[1];
        //System.out.println("quale mela ? " + m);
        
        int[] elenco_qta = {5, 9, 34, 90};
        
        //CICLI - FOR
        for(int i = 0; i < mele.length; i++){
            
            if(i != mele.length - 1) System.out.println(mele[i]);
        }
        
        //CICLO WHILE
        int q = 0;
        int somma = 0;
        while(q < elenco_qta.length){
            
            System.out.println(elenco_qta[q]);
            somma += elenco_qta[q];
            q++;
        }
        double media = somma / elenco_qta.length;
        
        System.out.println("somma: " + somma);
        System.out.println("media: " + media);
        
        
    }
    
    public static void esempiConnessioneMysql(){
        
        //ESEGUIBILE DI JAVA - jar
        
        //CONNESSIONE AL DATABASE MYSQL DA JAVA => JDBC (java database connectivity)
        
        //Utility util = new Utility();       //instanza di classe
        
        
        
        //SELECT o READ
        String selectUtenti = "select * from utenti where attivo = 1 and canc = 0";
        try{
            PreparedStatement ps = Utility.conn.prepareStatement(selectUtenti);
            ResultSet resultUtenti =  ps.executeQuery();
            
            while(resultUtenti.next()){
                int id_utente = resultUtenti.getInt("id_utente");
                String user = resultUtenti.getString("username");
                String email = resultUtenti.getString("email");
                String cell = resultUtenti.getString("cellulare");
                System.out.println("id_utente: " + id_utente + " Username: " + user + " E-Mail: " + email + " Cellulare: " + cell);
                
                //esercizio 2
                //stampare a video anche le altre colonne della tabella utenti ad eccezione di password e canc
                //extra. personalizzazione della stampa a video
            }
            
            Utility.conn.close();
        }
        catch(Exception e){
            System.err.println("Errore di select utenti mysql: " + e.getMessage());
        }
    }
    
    public static void inserisciUtenti(){
        //1. chiedere tutti i dati all'utente esterno (sono 4)
        //2 controlliamo che siano inseriti bene, e che email abbiamo almeno @ e cellulare >=10 e password >=6
        //3. inseriamo in mysql tabella utenti
        //4. messaggio di successo se tutto andato bene.
        
        //1. 
        System.out.println("Inserire nuovo USERNAME\n");
        String user = scan.nextLine();
        
        while(user == ""){
            System.out.println("Inserire un utente valido. ");
            user = scan.nextLine();
        }
        
        System.out.println("Inserire nuova PASSWORD di almeno 6 caratteri ");
        String pass = scan.nextLine(); //fabio
        
        while(pass.length() < 6){
            System.out.println("La password è troppo corta. Inserire almeno 6 caratteri ");
            pass = scan.nextLine(); //fabio1
        }
        System.out.println("Inserire la conferma della PASSWORD ");
        String passConf = scan.nextLine();
        
        while(!passConf.equals(pass)) {
            System.out.println("Le due password devono coincidere. Riprova.. ");
            passConf = scan.nextLine();
        }
        
        System.out.println("Inserire nuova E-MAIL ");
        String mail = scan.nextLine();
        
        while (!mail.contains("@")){
            System.out.println("E-mail non corretta! (manca la @). Riprova.. ");
            mail = scan.nextLine();
        } 
        while (!mail.contains(".")){
            System.out.println("E-mail non corretta! (manca il .). Riprova.. ");
            mail = scan.nextLine();
        } 
        
        System.out.println("Inserire la conferma della E-MAIL ");
        String mailConf = scan.nextLine();
        
        while (!mailConf.equals(mail)) {
            System.out.println("Le due e-mail devono coincidere. Riprova.. ");
            mailConf = scan.nextLine();
        }
                
        System.out.println("Inserire Numero di Cellulare");
        String cell = scan.nextLine();
        
        while (cell.length() <10 ){
        
            System.out.println("Il numero non e' completo. Inserire almeno 10 numeri");
            cell = scan.nextLine();
        }
        //3.
        String insertUtente = "INSERT INTO utenti (username, password, email, cellulare) "
                                       + " VALUES ('"+user+"',SHA2('"+pass+"',256),'"+mail+"','"+cell+"')";
        try{
            PreparedStatement ps = Utility.conn.prepareStatement(insertUtente);
            ps.executeUpdate();
           
            Utility.conn.close();
        }
        catch(Exception e){
            System.err.println("Errore di insert utenti mysql: " + e.getMessage() + "\n" + insertUtente);
        }
        
        
        //1. creare un menu
        //2. voce 1. visualizza utenti
        //3. voce 2. inserisci utenti
        //4. a secondo della voce selezionata chiamare il metodo che abbiamo già fatto.
    }
}
