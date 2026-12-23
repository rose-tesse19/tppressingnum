/*
TESSE Rose 
HAQUIN Camille
gp B 
rôle : Programme permettant de gérer les activités d'un pressing
17/11/2026
 */
package tppressing;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author roset
 */
public class Depot {

    // Attributs
    private int num;                // numéro du dépôt
    private Client client;          // client qui a déposé le vêtement
    private Prestation prest;       // prestation choisie
    private double prix;            // prix de la prestation
    private LocalDateTime dateD;    // jour et heure du dépôt
    private LocalDateTime dateR;    // jour et heure de la récupération (null tant que non récupéré)

    // Constructeur
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }

    // Méthode toString
    @Override
    public String toString() {
        String s = "Depot numero " + num
                + System.lineSeparator() + client
                + System.lineSeparator() + prest
                + "\n Prix : " + prix + " euros"
                + "\n  Depose le : " + dateD;
        if (dateR != null) {
            s += "\n  Recupere le : " + dateR;
        } else {
            s += "\n  Pas encore recupere";
        }
        return s;
    }

    

    public void retirer() {
        this.dateR = LocalDateTime.now();
    }
    
    // remet la date de recuperation lue dans le fichier
    public void restaurerDateR(LocalDateTime date) {
        this.dateR = date;
    }

    public Client getClient() {
    return client;
        }
    
    public boolean recuperer() {
     return dateR != null;
        }
    
    public LocalDateTime getDateD(){
        return dateD;
    }

    //String versFichier() {
    // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    //}
    public String versFichier() {
        if (dateR!=null){
            //.format(DateTimeFormatter.ofPattern("YYYY-MM-DD"))
            //.format(DateTimeFormatter.ofPattern("YYYY-MM-DD"))
        return num + " : " + dateD + " : " + dateR  
                + System.lineSeparator() + client.versFichier2()
                + System.lineSeparator() + prest.versFichier()+ " : "+ prix;
    }else {
            return num + " : " + dateD  
                + System.lineSeparator() + client.versFichier2()
                + System.lineSeparator() + prest.versFichier()+ " : "+ prix;
    }
  }
}
