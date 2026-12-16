package Composite.Exemple_Cours;

public class Client {
     public static void main(String[] args) {
        Fenetre fenetre = new FenetreSimple();
        fenetre = new DecorateurVertical(fenetre);
        fenetre = new DecorateurCurseurHorizontal(fenetre);

        fenetre.dessiner();
        System.out.println("Description : " + fenetre.decrire());
    }

}
