package com.vincenzomartorelli.corsojava;

import java.sql.DriverManager;
import java.util.*;
import java.time.*;
import java.sql.*;
<<<<<<< HEAD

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
        //inserisciUtenti();
        vediMenu();
        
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
        
        //ESERCIZIO COSTRUZIONE GESTIONALE - TESSILE (dett: dipendenti in gruppi per clienti)
        //1. selezioniamo un menu con le voci appropriate dalla tabella mysql con nome menu
        //2. ogni voce padre 0 avra le sue sottovoci e creiamo ad usempio quelle per utenti.
        //3. a secondo della voce selezionata chiamare il metodo che si andra a lanciare.
        
        
        
    }
    
    public static void vediMenu (){
        //Creazione del menu principale
        String selectMenu = "select id_menu, voce from menu where padre = 0 and canc = 0";
        try{
            PreparedStatement ps = Utility.conn.prepareStatement(selectMenu);
            ResultSet resultMenu =  ps.executeQuery();
            
            System.out.print("\n");
            System.out.println(Colori.GIALLO_DARK + "---MENU PRINCIPALE---" + Colori.RESET );
            System.out.print("\n");
            
            while(resultMenu.next()){
                int id_menu = resultMenu.getInt("id_menu");
                String voce = resultMenu.getString("voce");
                System.out.println(Colori.VERDE + id_menu + " " + voce + Colori.RESET);

                
            }
            
            System.out.print("\n");
            System.out.println(Colori.CIANO + "Scegli la voce di menu..." + Colori.RESET );
            
            //piano A
            int scelta = scan.nextInt();
            scan.nextLine();
            
            //piano B
            //String eta = scan.nextLine(); //"52"
            //convertire string a intero
            //int eta_int = Integer.parseInt(eta);
            
            //piano C
            //String eta_str = scan.nextLine(); //"52"

            
            String selectSottoMenu = "select id_menu, voce, id_sottomenu from menu where padre = "+scelta+" and canc = 0";
            
            if(scelta == 1){
                //gestioneUtenti;
                
                PreparedStatement psUtenti = Utility.conn.prepareStatement(selectSottoMenu);
                ResultSet resultSottoMenu =  psUtenti.executeQuery();
            
                System.out.println("\n---GESTIONE UTENTI---\n");

                while(resultSottoMenu.next()){
                    int id_menu = resultSottoMenu.getInt("id_sottomenu");
                    String voce = resultSottoMenu.getString("voce");
                    System.out.println(id_menu + " " + voce);
                }
                //FARE - PRINT E SCAN
                System.out.println("\nScegli la voce di menu...");
                int sceltaSottoMenu = scan.nextInt();
                scan.nextLine();

                
                //scleta del sottomenu e fare le operazioni
                if(sceltaSottoMenu == 1){
                    System.out.println("Inserisci nuovo Username \n");
                    String username = scan.nextLine();

                    System.out.println("Inserisci password \n");
                    String password = scan.nextLine();

                    System.out.println("Inserisci e-mail \n");
                    String email = scan.nextLine();

                    System.out.println("Inserisci Numero di Telefono \n");
                    String cellulare = scan.nextLine();
                    
                    //SQL INSERT
                    String insertUtente = "INSERT INTO utenti (username, password, email, cellulare) VALUES ('"+username+"','SHA2"+password+"','"+email+"','"+cellulare+"')";
                                            
                    System.out.println(insertUtente);
                    
                    PreparedStatement psInsertUtente = Utility.conn.prepareStatement(insertUtente);
                    psInsertUtente.executeUpdate();
                   
                    System.out.println("Utente '" + username + "' aggiunto con successo!");
                    
                    
                    
                }
                 if(sceltaSottoMenu == 2){
                        
                    System.out.println("Scegli utente da aggiornare \n");
                    String selectVisulaizzaUtenti = "select id_utente, username from utenti where attivo = 1 and canc = 0";

                    PreparedStatement psVisulaizzaUtenti = Utility.conn.prepareStatement(selectVisulaizzaUtenti);
                    ResultSet resultVisulaizzaUtenti =  psVisulaizzaUtenti.executeQuery();

                    System.out.println("\n---ELENCO UTENTI DA AGGIORNARE---\n");

                    while(resultVisulaizzaUtenti.next()){
                        int id_utente = resultVisulaizzaUtenti.getInt("id_utente");
                        String username = resultVisulaizzaUtenti.getString("username");
                        System.out.println(id_utente + " " + username);
                    }
                    //FARE - PRINT 

                    int id_utenteUpdate = scan.nextInt(); //"4"
                    scan.nextLine();

                    System.out.println("Aggiorna Username \n");
                    String usernameUpdate = scan.nextLine();

                    System.out.println("Aggiorna password \n");
                    String passwordUpdate = scan.nextLine();

                    System.out.println("Aggiorna e-mail \n");
                    String emailUpdate = scan.nextLine();

                    System.out.println("Aggiorna Numero di Telefono \n");
                    String cellulareUpdate = scan.nextLine();
                    
                    //SQL UPDATE
                    String updateUtente = "UPDATE utenti "
                                            + "SET username = '"+usernameUpdate+"', "
                                            + "password = SHA2('"+passwordUpdate+"', 256), "
                                            + "email = '"+emailUpdate+"', "
                                            + "cellulare = '"+cellulareUpdate+"' "
                                            + "WHERE id_utente = " + id_utenteUpdate;
                    System.out.println(updateUtente);
                    
                    PreparedStatement psUpdateUtente = Utility.conn.prepareStatement(updateUtente);
                    psUpdateUtente.executeUpdate();
                   
                    System.out.println("Utente '" + usernameUpdate + "' aggiornato con successo!");
                }
                 
                 if(sceltaSottoMenu == 3){
                        
                    System.out.println("Visualizza di seguito tutti gli utenti \n");
                    String selectVisulaizzaUtenti = "select id_utente, username, attivo, canc from utenti";

                    PreparedStatement psVisulaizzaUtenti = Utility.conn.prepareStatement(selectVisulaizzaUtenti);
                    ResultSet resultVisulaizzaUtenti =  psVisulaizzaUtenti.executeQuery();

                    System.out.println("\n---ELENCO UTENTI---\n");

                    while(resultVisulaizzaUtenti.next()){
                        int id_utente = resultVisulaizzaUtenti.getInt("id_utente");
                        String username = resultVisulaizzaUtenti.getString("username");
                        int attivo = resultVisulaizzaUtenti.getInt("attivo");
                        int canc = resultVisulaizzaUtenti.getInt("canc");
                        System.out.println(id_utente + " " + username + " attivo: " + attivo + " canc: " + canc);
                    }
                    
                }
                 if(sceltaSottoMenu == 4){
                        
                    System.out.println("Visualizza di seguito gli utenti \n");
                    String selectVisulaizzaUtenti = "select id_utente, username, canc from utenti where attivo = 1 and canc = 0";

                    PreparedStatement psVisulaizzaUtenti = Utility.conn.prepareStatement(selectVisulaizzaUtenti);
                    ResultSet resultVisulaizzaUtenti =  psVisulaizzaUtenti.executeQuery();

                    System.out.println("\n---ELENCO UTENTI DA CANCELLARE---\n");

                    while(resultVisulaizzaUtenti.next()){
                        int id_utente = resultVisulaizzaUtenti.getInt("id_utente");
                        String username = resultVisulaizzaUtenti.getString("username");
                        System.out.println(id_utente + " " + username);
                    }
                    
                    int id_utenteDelete = scan.nextInt(); //scelta untente da concelellare
                    scan.nextLine();
                    System.out.println("Confermi di voler cancellare l'utente selezionato? si/no \n");
                    String sceltaDelete = scan.nextLine();
                    if(sceltaDelete == "si"){
                        //1. SQL UPDATE CANC = 1 per utente selezzionato
                        //2. aggiungere a menu tabella mysql voce Recupera utente
                        //3. fare if per il nuovo menu recupera utente. visualizzare solo gli utenti con canc = 1
                        //4, operazione sql recuopera utente canc = 0, del utente selezionato
                        
                    }
                    else if(sceltaDelete == "no"){
                        System.out.println("hai scelto di non cancellare nessun utente.\n");
                    }
                    
                }
            }    
               
                
           
            
            
            if(scelta == 2){
                //gestioneClienti
                PreparedStatement psClienti = Utility.conn.prepareStatement(selectSottoMenu);
                ResultSet resultSottoMenu =  psClienti.executeQuery();
            
                System.out.println("\n---GESTIONE CLIENTI---\n");

                while(resultSottoMenu.next()){
                    int id_menu = resultSottoMenu.getInt("id_sottomenu");
                    String voce = resultSottoMenu.getString("voce");
                    System.out.println(id_menu + " " + voce);
                }
                //FARE - PRINT E SCAN
                System.out.println("\nScegli la voce di menu...");
                int sceltaSottoMenu = scan.nextInt();
                scan.nextLine();

                
                //scleta del sottomenu e fare le operazioni
                if(sceltaSottoMenu == 1){
                    System.out.println("Inserisci nuovo Cliente \n");
                    String username = scan.nextLine();
                    
                    System.out.println("Inserisci Ragione Sociale \n");
                    String ragsoc = scan.nextLine();
                    
                    System.out.println("Inserisci p.iva o cod fiscale \n");
                    String piva_cf = scan.nextLine();

                    System.out.println("Inserisci e-mail \n");
                    String email = scan.nextLine();
                    
                    System.out.println("Inserisci indirizzo \n");
                    String indirizzo = scan.nextLine();
                    
                    System.out.println("Inserisci cap \n");
                    String cap = scan.nextLine();
                    
                    System.out.println("Inserisci Citta' \n");
                    String citta = scan.nextLine();
                    
                    System.out.println("Inserisci provincia \n");
                    String provincia = scan.nextLine();
                    
                    System.out.println("Inserisci Stato \n");
                    String stato = scan.nextLine();

                    System.out.println("Inserisci Numero di Telefono \n");
                    String cellulare = scan.nextLine();
                    
                    //SQL INSERT
                    String insertCliente = "INSERT INTO clienti (ragsoc, piva, email, indirizzo, cap, citta, provincia, stato, tel_cell)"
                            + " VALUES ('"+ragsoc+"','"+piva_cf+"','"+email+"','"+indirizzo+"','"+cap+"','"+citta+"',"
                            + "'"+provincia+"','"+stato+"','"+cellulare+"')";
                    
                                            
                    System.out.println(insertCliente);
                    
                    PreparedStatement psInsertCliente = Utility.conn.prepareStatement(insertCliente);
                    psInsertCliente.executeUpdate();
                   
                    System.out.println("Cliente '" + username + "' aggiunto con successo!");
                    
                    
                    
                }
                
                if(sceltaSottoMenu == 2){
                        
                    System.out.println("Scegli cliente da aggiornare \n");
                    String selectVisulaizzaClienti = "select id_cliente, ragsoc from clienti where canc = 0";

                    PreparedStatement psVisulaizzaClienti = Utility.conn.prepareStatement(selectVisulaizzaClienti);
                    ResultSet resultVisulaizzaClienti =  psVisulaizzaClienti.executeQuery();

                    System.out.println("\n---ELENCO CLIENTI DA AGGIORNARE---\n");

                    while(resultVisulaizzaClienti.next()){
                        int id_cliente = resultVisulaizzaClienti.getInt("id_cliente");
                        String ragsoc = resultVisulaizzaClienti.getString("RagSoc");
                        System.out.println(id_cliente + " " );
                    }
                    //FARE - PRINT 

                    int id_clienteUpdate = scan.nextInt(); //"4"
                    scan.nextLine();
                    
                    //1o passaggio
                    //andare sul db e prendere tutti i dati del cliente che ha id_cliente = quello selezionato.

                    System.out.println("Aggiorna Ragione Sociale (premi invio per non aggiornare)\n");
                    String ragsocUpdate = scan.nextLine();

                    System.out.println("Aggiorna p.IVA (premi invio per non aggiornare) \n");
                    String pivaUpdate = scan.nextLine();

                    System.out.println("Aggiorna e-mail (premi invio per non aggiornare) \n");
                    String emailUpdate = scan.nextLine();
                    
                    System.out.println("Aggiorna cod Fiscale (premi invio per non aggiornare) \n");
                    String codfiscUpdate = scan.nextLine();

                    System.out.println("Aggiorna Numero di Telefono (premi invio per non aggiornare) \n");
                    String tel_cellUpdate = scan.nextLine();
                    
                    System.out.println("Aggiorna indirizzo (premi invio per non aggiornare) \n");
                    String indirizzoUpdate = scan.nextLine();
                    
                    System.out.println("Aggiorna cap (premi invio per non aggiornare) \n");
                    String capUpdate = scan.nextLine();
                    
                    System.out.println("Aggiorna citta' (premi invio per non aggiornare) \n");
                    String cittaUpdate = scan.nextLine();
                    
                    System.out.println("Aggiorna provincia (premi invio per non aggiornare) \n");
                    String provinciaUpdate = scan.nextLine();
                    
                    System.out.println("Aggiorna stato (premi invio per non aggiornare) \n");
                    String statoUpdate = scan.nextLine();
                    
                    
                    //SQL UPDATE
                    String updateCliente = "UPDATE utenti SET ";
                    
                    Boolean isRagsocUpdate = false;
                    Boolean isPivaUpdate = false;
                    Boolean isemailUpdate = false;
                    Boolean iscodfiscUpdate = false;
                    Boolean istel_cellUpdate = false;
                    Boolean isindirizzoUpdate = false;
                    Boolean iscapUpdate = false;
                    Boolean iscittaUpdate = false;
                    Boolean isprovinciaUpdate = false;
                    Boolean isstatoUpdate = false;
                    
                    if(ragsocUpdate != "") {
                        updateCliente += " ragscoc = '"+ragsocUpdate+"', ";
                        isRagsocUpdate = true;
                    }
                    
                    if(pivaUpdate != "") {
                        updateCliente += " piva = '"+pivaUpdate+"', ";
                        isPivaUpdate = true;
                    }
                    
                    if(emailUpdate != "") {
                        updateCliente += " email = '"+emailUpdate+"', ";
                        isemailUpdate = true;
                    }
                    if(codfiscUpdate != "") {
                        updateCliente += " codfisc = '"+codfiscUpdate+"', ";
                        iscodfiscUpdate = true;
                    }
                    if(tel_cellUpdate != "") {
                        updateCliente += " tel_cell = '"+tel_cellUpdate+"', ";
                        istel_cellUpdate = true;
                    }
                    
                    if(indirizzoUpdate != "") {
                        updateCliente += " indirizzo = '"+indirizzoUpdate+"', ";
                        isemailUpdate = true;
                    }
                    
                    if(capUpdate != "") {
                        updateCliente += " cap = '"+capUpdate+"', ";
                        isindirizzoUpdate = true;
                    }
                    
                    if(cittaUpdate != "") {
                        updateCliente += " citta = '"+cittaUpdate+"', ";
                        iscittaUpdate = true;
                    }
                    
                    if(provinciaUpdate != "") {
                        updateCliente += " provincia = '"+provinciaUpdate+"', ";
                        isprovinciaUpdate = true;
                    }
                    
                    if(statoUpdate != "") {
                        updateCliente += " stato = '"+statoUpdate+"' ";
                        isstatoUpdate = true;
                    }
                    
                    updateCliente += " WHERE id_utente = " + id_clienteUpdate;
                    
                    //DA FARE. se tellcell = true, allora si prendere tutto il pezzo codice di telcell e si toglie la virgola finale.
                    
                    System.out.println(updateCliente);
                    
                    PreparedStatement psUpdateUtente = Utility.conn.prepareStatement(updateCliente);
                    psUpdateUtente.executeUpdate();
                   
                    System.out.println("Cliente '" + ragsocUpdate + "' aggiornato con successo!");
                }
                
                
                
                
                
                
=======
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
        //inserisciUtenti();
        vediMenu();
        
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
        
        //ESERCIZIO COSTRUZIONE GESTIONALE - TESSILE (dett: dipendenti in gruppi per clienti)
        //1. selezioniamo un menu con le voci appropriate dalla tabella mysql con nome menu
        //2. ogni voce padre 0 avra le sue sottovoci e creiamo ad usempio quelle per utenti.
        //3. a secondo della voce selezionata chiamare il metodo che si andra a lanciare.
        
        
        
    }
    
    public static void vediMenu (){
        //Creazione del menu principale
        String selectMenu = "select id_menu, voce from menu where padre = 0 and canc = 0";
        try{
            PreparedStatement ps = Utility.conn.prepareStatement(selectMenu);
            ResultSet resultMenu =  ps.executeQuery();
            
            System.out.println("\n---MENU PRINCIPALE---\n");
            
            while(resultMenu.next()){
                int id_menu = resultMenu.getInt("id_menu");
                String voce = resultMenu.getString("voce");
                System.out.println(id_menu + " " + voce);

                
            }
            System.out.println("\nScegli la voce di menu...");
            //piano A
            int scelta = scan.nextInt();
            scan.nextLine();
            
            //piano B
            //String eta = scan.nextLine(); //"52"
            //convertire string a intero
            //int eta_int = Integer.parseInt(eta);
            
            //piano C
            //String eta_str = scan.nextLine(); //"52"

            
            String selectSottoMenu = "select id_menu, voce, id_sottomenu from menu where padre = "+scelta+" and canc = 0";
            
            if(scelta == 1){
                //gestioneUtenti;
                
                PreparedStatement psUtenti = Utility.conn.prepareStatement(selectSottoMenu);
                ResultSet resultSottoMenu =  psUtenti.executeQuery();
            
                System.out.println("\n---GESTIONE UTENTI---\n");

                while(resultSottoMenu.next()){
                    int id_menu = resultSottoMenu.getInt("id_sottomenu");
                    String voce = resultSottoMenu.getString("voce");
                    System.out.println(id_menu + " " + voce);
                }
                //FARE - PRINT E SCAN
                System.out.println("\nScegli la voce di menu...");
                int sceltaSottoMenu = scan.nextInt();
                scan.nextLine();

                
                //scleta del sottomenu e fare le operazioni
                if(sceltaSottoMenu == 1){
                    System.out.println("Inserisci nuovo Username \n");
                    String username = scan.nextLine();

                    System.out.println("Inserisci password \n");
                    String password = scan.nextLine();

                    System.out.println("Inserisci e-mail \n");
                    String email = scan.nextLine();

                    System.out.println("Inserisci Numero di Telefono \n");
                    String cellulare = scan.nextLine();
                    
                    //SQL INSERT
                    String insertUtente = "INSERT INTO utenti (username, password, email, cellulare) VALUES ('"+username+"','SHA2"+password+"','"+email+"','"+cellulare+"')";
                                            
                    System.out.println(insertUtente);
                    
                    PreparedStatement psInsertUtente = Utility.conn.prepareStatement(insertUtente);
                    psInsertUtente.executeUpdate();
                   
                    System.out.println("Utente '" + username + "' aggiunto con successo!");
                    
                    
                    
                }
                 if(sceltaSottoMenu == 2){
                        
                    System.out.println("Scegli utente da aggiornare \n");
                    String selectVisulaizzaUtenti = "select id_utente, username from utenti where attivo = 1 and canc = 0";

                    PreparedStatement psVisulaizzaUtenti = Utility.conn.prepareStatement(selectVisulaizzaUtenti);
                    ResultSet resultVisulaizzaUtenti =  psVisulaizzaUtenti.executeQuery();

                    System.out.println("\n---ELENCO UTENTI DA AGGIORNARE---\n");

                    while(resultVisulaizzaUtenti.next()){
                        int id_utente = resultVisulaizzaUtenti.getInt("id_utente");
                        String username = resultVisulaizzaUtenti.getString("username");
                        System.out.println(id_utente + " " + username);
                    }
                    //FARE - PRINT 

                    int id_utenteUpdate = scan.nextInt(); //"4"
                    scan.nextLine();

                    System.out.println("Aggiorna Username \n");
                    String usernameUpdate = scan.nextLine();

                    System.out.println("Aggiorna password \n");
                    String passwordUpdate = scan.nextLine();

                    System.out.println("Aggiorna e-mail \n");
                    String emailUpdate = scan.nextLine();

                    System.out.println("Aggiorna Numero di Telefono \n");
                    String cellulareUpdate = scan.nextLine();
                    
                    //SQL UPDATE
                    String updateUtente = "UPDATE utenti "
                                            + "SET username = '"+usernameUpdate+"', "
                                            + "password = SHA2('"+passwordUpdate+"', 256), "
                                            + "email = '"+emailUpdate+"', "
                                            + "cellulare = '"+cellulareUpdate+"' "
                                            + "WHERE id_utente = " + id_utenteUpdate;
                    System.out.println(updateUtente);
                    
                    PreparedStatement psUpdateUtente = Utility.conn.prepareStatement(updateUtente);
                    psUpdateUtente.executeUpdate();
                   
                    System.out.println("Utente '" + usernameUpdate + "' aggiornato con successo!");
                }
                 
                 if(sceltaSottoMenu == 3){
                        
                    System.out.println("Visualizza di seguito tutti gli utenti \n");
                    String selectVisulaizzaUtenti = "select id_utente, username, attivo, canc from utenti";

                    PreparedStatement psVisulaizzaUtenti = Utility.conn.prepareStatement(selectVisulaizzaUtenti);
                    ResultSet resultVisulaizzaUtenti =  psVisulaizzaUtenti.executeQuery();

                    System.out.println("\n---ELENCO UTENTI---\n");

                    while(resultVisulaizzaUtenti.next()){
                        int id_utente = resultVisulaizzaUtenti.getInt("id_utente");
                        String username = resultVisulaizzaUtenti.getString("username");
                        int attivo = resultVisulaizzaUtenti.getInt("attivo");
                        int canc = resultVisulaizzaUtenti.getInt("canc");
                        System.out.println(id_utente + " " + username + " attivo: " + attivo + " canc: " + canc);
                    }
                    
                }
                 if(sceltaSottoMenu == 4){
                        
                    System.out.println("Visualizza di seguito gli utenti \n");
                    String selectVisulaizzaUtenti = "select id_utente, username, canc from utenti where attivo = 1 and canc = 0";

                    PreparedStatement psVisulaizzaUtenti = Utility.conn.prepareStatement(selectVisulaizzaUtenti);
                    ResultSet resultVisulaizzaUtenti =  psVisulaizzaUtenti.executeQuery();

                    System.out.println("\n---ELENCO UTENTI DA CANCELLARE---\n");

                    while(resultVisulaizzaUtenti.next()){
                        int id_utente = resultVisulaizzaUtenti.getInt("id_utente");
                        String username = resultVisulaizzaUtenti.getString("username");
                        System.out.println(id_utente + " " + username);
                    }
                    
                    int id_utenteDelete = scan.nextInt(); //scelta untente da concelellare
                    scan.nextLine();
                    System.out.println("Confermi di voler cancellare l'utente selezionato? si/no \n");
                    String sceltaDelete = scan.nextLine();
                    if(sceltaDelete == "si"){
                        //1. SQL UPDATE CANC = 1 per utente selezzionato
                        //2. aggiungere a menu tabella mysql voce Recupera utente
                        //3. fare if per il nuovo menu recupera utente. visualizzare solo gli utenti con canc = 1
                        //4, operazione sql recuopera utente canc = 0, del utente selezionato
                        
                    }
                    else if(sceltaDelete == "no"){
                        System.out.println("hai scelto di non cancellare nessun utente.\n");
                    }
                    
                }
            }    
               
                
           
            
            
            if(scelta == 2){
                //gestioneClienti
>>>>>>> origin/main
            }
            if(scelta == 3){
                //gesioneDipendenti
            }
            if(scelta == 4){
                //gestioneGruppi
            }
            if(scelta == 5){
                //gestioneOrdini
            }
            if(scelta == 6){
                //gestioneMenu
            }
            if(scelta == 7){
                //esci
            }
            
            Utility.conn.close();
        }
        catch(Exception e){
            System.err.println("Errore di select utenti mysql: " + e.getMessage());
        }
    }
    
}
