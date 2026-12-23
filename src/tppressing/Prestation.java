/*
TESSE Rose 
HAQUIN Camille
gp B 
rôle : Programme permettant de gérer les activités d'un pressing
17/11/2026
 */
package tppressing;

import java.util.Scanner;

/**
 *
 * @author roset
 */
public abstract class Prestation {
    private char categorie;
    
    public Prestation (char categorie){ // pas abstraite, un constructeur ne peut jamais l'etre.
        this.categorie = categorie;
    }
    
   public static char choisirCategorie(Scanner sc) { // pas abstraite : c'est une methode static,
    while (true) {
        System.out.println("Categorie du vetement :");
        System.out.println("  A : leger (chemise, t-shirt, jupe...)");
        System.out.println("  B : poids moyen (pantalon, veste...)");
        System.out.println("  C : lourd (manteau, doudoune, trench...)");
        String choixCategorie = sc.nextLine().toUpperCase();

        if (choixCategorie.equals("A") || choixCategorie.equals("B") || choixCategorie.equals("C")) {
            return choixCategorie.charAt(0);   // saisie valide : on sort de la méthode
        }
        System.out.println("Saisie impossible, tapez A, B ou C."); // pas de return ici : la boucle recommence
    }
}
            
    @Override
    public String toString(){   // pas abstraite : elle a un code commun avec super.toString()
        return "Prestation pour une categorie : " +categorie;
    }
    
   public double lavage(double[][] tabTarifs) {   // pas abstraite : meme calcul pour toutes les prestations.
        return tabTarifs[0][categorie - 'A'];  // ligne 0 correspond au lavage 
        }

    public double sechage(double[][] tabTarifs) { // pas abstraite : meme calcul pour toutes les prestations
        return tabTarifs[1][categorie - 'A'];     //ligne 1 correspond au séchage
        }

    public double detachage(double[][] tabTarifs) {  // Pas abstraite : meme calcul redefini dans PrestationIntensive
        return tabTarifs[2][categorie - 'A'];    //ligne 2 correspond au detachage 
            } 
    
    public double repassage(double[][] tabTarifs) {   // Pas abstraite : meme calcul pour toutes les prestations
        return tabTarifs[3][categorie - 'A'];
        }
    
    public abstract double nettoyage (double[][] tabTarifs); // Abstraite : le prix depend du type de prestation,chaque classe prestation doit ecrire son propre calcul

        
    
    
    
    public String versFichier(){ // Pas abstraite : la categorie est ecrite pour toutes les prestations 
    return categorie +"";
        }
}
