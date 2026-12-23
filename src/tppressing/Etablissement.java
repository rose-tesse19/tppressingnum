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

}
