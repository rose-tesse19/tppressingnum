/*
TESSE Rose 
HAQUIN Camille
gp B 
rôle : Programme permettant de gérer les activités d'un pressing
17/11/2026
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author roset
 */
public class Etablissement {

    // Attributs
    private String nom;               // nom de l'établissement
    private int nbreClients;          // nombre de clients de l'établissement
    private int nbreDepots;           // nombre de dépôts effectués dans l'établissement
    private Client[] tabClients;      // tableau contenant tous les clients
    private Depot[] tabDepots;        // tableau contenant tous les dépôts
    private double[][] tabTarifs;     // tarifs pratiqués par l'établissement

    private static final int MAX_CLIENTS = 25;   // taille du tableau de clients
    private static final int MAX_DEPOTS = 60;    // taille du tableau de dépôts

    //partie 2 
    private static final String FICH_CLIENTS = "FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDepots.txt";

    public static double[][] Tarifs() {
        return new double[][]{
            {8, 12, 14},
            {4, 4.2, 4.4},
            {3, 4.5, 5.25},
            {5, 5, 8}
        };
    }

    // Constructeur
    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    // Méthode afficher
    public void afficher() {
        System.out.println("Etablissement : " + nom);

        System.out.println("Clients (" + nbreClients + ") :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }

        System.out.println("Dépôts (" + nbreDepots + ") :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }
    }

    public Client ajouter(String nom, String tel) {
        if (nbreClients >= MAX_CLIENTS) {
            return null;   // tableau plein
        }
        Client c = new Client(nom, tel);
        tabClients[nbreClients] = c;
        nbreClients++;
        return c;
    }

    public Client ajouter(String nom, String tel, String email) {
        if (nbreClients >= MAX_CLIENTS) {
            return null;   // tableau plein
        }
        Client c = new Client(nom, tel, email);
        tabClients[nbreClients] = c;
        nbreClients++;
        return c;
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        if (nbreDepots >= MAX_DEPOTS) {
            return -1;   //plus de place
        }

        PrestationExpress pE = new PrestationExpress(categorie, repassage);
        double prix = pE.nettoyage(tabTarifs);
        Depot d = new Depot(nbreDepots + 1, client, pE, prix, LocalDateTime.now());
        tabDepots[nbreDepots] = d;
        nbreDepots++;
        return prix;

    }

    public double ajouter(Client client, char categorie) {

        if (nbreDepots >= MAX_DEPOTS) {
            return -1;   //plus de place
        }

        PrestationStandard pS = new PrestationStandard(categorie);
        double prix = pS.nettoyage(tabTarifs);
        Depot d = new Depot(nbreDepots + 1, client, pS, prix, LocalDateTime.now());
        tabDepots[nbreDepots] = d;
        nbreDepots++;
        return prix;
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        if (nbreDepots >= MAX_DEPOTS) {
            return -1;   //plus de place
        }

        PrestationIntensive pI = new PrestationIntensive(categorie, typeTache);
        double prix = pI.nettoyage(tabTarifs);
        Depot d = new Depot(nbreDepots + 1, client, pI, prix, LocalDateTime.now());
        tabDepots[nbreDepots] = d;
        nbreDepots++;
        return prix;
    }

    //partie 2 
   public void deposer(){
    Scanner sc = new Scanner(System.in);

    // On demande qui est le client 
    System.out.println("Nom ?");
    String nomClient = sc.nextLine();
    System.out.println("Telephone ?");
    String tel = sc.nextLine();

    // On le cherche, et s'il n'existe pas on l'ajoute
    Client client = rechercher(nomClient, tel);
    if (client == null) {
        client = ajouter(nomClient, tel);
    }

    String autreVetement = "oui";
    while (autreVetement.equals("oui")) {
        // On demande le vetement
        char categorie = Prestation.choisirCategorie(sc);
        System.out.println("1 = standard, 2 = express, 3 = intensive");
        int choix = Integer.parseInt(sc.nextLine());

        // On enregistre le depot
        double prix;
        if (choix == 1) {
            prix = ajouter(client, categorie);
        } else if (choix == 2) {
            System.out.println("Est ce qu'il faut le faire repasser ? (oui ou non)");
            boolean repassage = sc.nextLine().equals("oui");
            prix = ajouter(client, categorie, repassage);
        } else {
            System.out.println("est ce qu'il y a une tache ? 0 = sueur, 1 = vin, 2 = graisse, 3 = encre");
            int tache = Integer.parseInt(sc.nextLine());
            prix = ajouter(client, categorie, tache);
        }
        System.out.println("Prix : " + prix + " euros");

        // On demande s'il y en a un autre
        System.out.println("Un autre vetement ? (oui ou non)");
        autreVetement = sc.nextLine();
    }
}
        
    public void retirer (){     
    Scanner sc = new Scanner(System.in);
   // On demande qui est le client                               
    System.out.println("Nom ?");  
    String nomClient = sc.nextLine();
    System.out.println("Telephone ?");
    String tel = sc.nextLine();
    
     Client client = rechercher(nomClient, tel);
    if (client == null) {
        System.out.println("Client inconnu");
        return;
    }
   // On affiche ses vetements pas encore recuperes
    int nombre = 0;
    for (int i = 0; i < nbreDepots; i++) {
        if (tabDepots[i].getClient() == client && !tabDepots[i].recuperer()) {
            System.out.println(tabDepots[i]);
            nombre++;
        }
    }
    if (nombre == 0) {
        System.out.println("Aucun vetement a recuperer");
        return;
    }
    // On enregistre la recuperation
    for (int i = 0; i < nbreDepots; i++) {
        if (tabDepots[i].getClient() == client && !tabDepots[i].recuperer()) {
            tabDepots[i].retirer();
        }
    }
    System.out.println(nombre + " vetement(s) recupere(s)");    
    }
    
    
    public void lister(LocalDate dateD){
    System.out.println("Depots du " + dateD + " :");
    int nombre = 0;

    for (int i = 0; i < nbreDepots; i++) {
        if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
            System.out.println(tabDepots[i]);
            nombre++;
        }
    }
    if (nombre == 0) {
        System.out.println("Aucun depot a cette date");
    }
}           
   public void lister (String nom, String tel, LocalDate dateDeb, LocalDate dateFin){
    // On cherche le client
    Client client = rechercher(nom, tel);
    if (client == null) {
        System.out.println("Client inconnu");
        return;
    }
    // On regarde les depots un par un
    for (int i = 0; i < nbreDepots; i++) {
        LocalDate date = tabDepots[i].getDateD().toLocalDate();

        if (tabDepots[i].getClient() == client
                && !date.isBefore(dateDeb)
                && !date.isAfter(dateFin)) {
            System.out.println(tabDepots[i]);
        }
    }   
   }
}
