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
public class Client {
    private String nom;
    private String tel;
    private String email;
    
    //constructeur qui permet de créer un client en donnant un nom et un numéro de téléphone
    public Client (String nom, String tel){
        this.nom = nom;
        this.tel = tel;
    }
    
    //constructeur qui permet de créer un client en donnant en plus une adresse électronique, lorsqu’elle est renseignée 
    public Client (String nom,String tel, String email){
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
    
    @Override
    public String toString(){
        String s = "Client : " +nom+ ", tel : " +tel;
        if (email !=null){
            s+= ", email : " +email;
        }
        return s;
    }
    
    //
    public boolean placerApres (Client autre) {
        int comparaison = this.nom.compareTo(autre.nom);
        if (comparaison > 0){
            return true;
        } 
        //if (comparaison<0){ return false;}
        else{
            return false;
        } 
    }
    
    public String getNom(){
        return nom;
    }
    public String getTel(){
        return tel;
    }
    
    
    // partie 2 question 3 
public String versFichier(){
    if(email==null){
         return nom+" : "+tel;
    }
    else 
         return nom+" : "+tel+" : "+email;
}

public String versFichier2() {
    return nom + " : " +tel;
}
}


