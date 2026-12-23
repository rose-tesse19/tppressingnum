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
public class PrestationExpress extends Prestation {
    private boolean repassage;
    
    public PrestationExpress(char categorie, boolean repassage){
        super (categorie);
        this.repassage = repassage;
    }
    
     @Override
    public String toString() {
        String s = "Prestation express : " + super.toString();
        if (repassage) {
            s += ", avec repassage";
        } else {
            s += ", sans repassage";
        }
        return s;
    }
    
    @Override
    public double nettoyage(double[][] tabTarifs) {
    double prix = lavage(tabTarifs) + sechage(tabTarifs);
    if (repassage) {
        prix += repassage(tabTarifs);
    }
    return prix;
    } 
    
    public String versFichier(){
    return super.versFichier() + " : " +repassage ;
}

}
