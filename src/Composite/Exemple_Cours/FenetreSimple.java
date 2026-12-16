package Composite.Exemple_Cours;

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
