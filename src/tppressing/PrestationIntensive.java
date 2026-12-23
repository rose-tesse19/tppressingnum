/*
TESSE Rose 
HAQUIN Camille
gp B 
rôle : Programme permettant de gérer les activités d'un pressing
17/11/2026
 */
package tppressing;

/**
 *
 * @author roset
 */
public class PrestationIntensive extends Prestation {
    private int typeTache; // 0 = sueur, 1 = vin, 2 = graisse, 3 = encre
    
    public PrestationIntensive(char categorie,int typeTache) {
        super(categorie);
        this.typeTache=typeTache;
        }
    
    
    @Override
    public double lavage(double[][] tabTarifs) {
        double prix = super.lavage(tabTarifs);
        return prix + prix * majoration();
        }
    
    

     @Override
    public double detachage(double[][] tabTarifs) {
        double prix = super.detachage(tabTarifs);
        return prix + prix * majoration();
        }
    
               
    private double majoration() {
    if (typeTache == 0) {
        return 0.10;   // sueur
    } else if (typeTache == 1) {
        return 0.20;   // vin
    } else if (typeTache == 2) {
        return 0.30;   // graisse
    } else {
        return 0.40;   // encre
    }
    }
   
    @Override
    public double nettoyage(double[][] tabTarifs) {
    return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs);
    }

    public String versFichier(){
    return super.versFichier() + " : " +typeTache ;
    }
    
    }
