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
public class PrestationStandard extends Prestation {
    
    public PrestationStandard(char categorie) {
        super(categorie);
    }
    
    @Override 
    public double nettoyage (double[][] tabTarifs) {
        return detachage(tabTarifs) + sechage (tabTarifs) + lavage (tabTarifs);                          
          }
    
    @Override
    public String toString() {
        return" PrestationStandard : " + super.toString();
    }
   
    }
