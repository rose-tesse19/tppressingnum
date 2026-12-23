/*
TESSE Rose 
HAQUIN Camille
gp B 
rôle : Programme permettant de gérer les activités d'un pressing
17/11/2026
 */
package tppressing;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author roset
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        // On cree l'etablissement
        Etablissement monEtab = new Etablissement("Pressing", Etablissement.Tarifs());

        // On charge les fichiers 
        if (new File("FichierClients.txt").exists()) {
            monEtab.depuisFicherClients();
        }
        if (new File("FichierDepots.txt").exists()) {
            monEtab.depuisFichierDepots();
        }

        // Le menu
        String choix = "";
        while (!choix.equals("0")) {
            System.out.println("     MENU     ");
            System.out.println("1 : Afficher l'etablissement");
            System.out.println("2 : Deposer des vetements");
            System.out.println("3 : Retirer des vetements");
            System.out.println("4 : Lister les depots d'une date");
            System.out.println("5 : Lister les depots d'un client entre deux dates");
            System.out.println("0 : Quitter");
            choix = sc.nextLine();

            if (choix.equals("1")) {
                monEtab.afficher();
            } else if (choix.equals("2")) {
                monEtab.deposer();
            } else if (choix.equals("3")) {
                monEtab.retirer();
            } else if (choix.equals("4")) {
                System.out.println("Date (exemple : 2026-12-03)");
                LocalDate date = LocalDate.parse(sc.nextLine());
                monEtab.lister(date);
            } else if (choix.equals("5")) {
                System.out.println("Nom ?");
                String nom = sc.nextLine();
                System.out.println("Telephone ?");
                String tel = sc.nextLine();
                System.out.println("Date de debut YYYY-MM-DD");
                LocalDate debut = LocalDate.parse(sc.nextLine());
                System.out.println("Date de fin YYYY-MM-DD");
                LocalDate fin = LocalDate.parse(sc.nextLine());
                monEtab.lister(nom, tel, debut, fin);
            }
        }

        
        monEtab.versFichierClients();
        monEtab.versFichierDepots();
        System.out.println("Au revoir ");
    }
}


    
