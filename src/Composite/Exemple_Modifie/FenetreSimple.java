package Composite.Exemple_Modifie;

public class FenetreSimple implements Fenetre {
     @Override
    public void dessiner() {
        System.out.println("Dessin d'une fenêtre simple.");
    }

    @Override
    public String decrire() {
        return "fenêtre simple";
    } 
    

}
