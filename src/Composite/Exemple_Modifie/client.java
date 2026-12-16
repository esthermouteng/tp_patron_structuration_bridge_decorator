package Composite.Exemple_Modifie;

import Composite.Exemple_Cours.FenetreSimple;

public class client {
    public static void main(String[] args) {
        String texteLong = "Bonjour, voici un texte assez long qui dépasse la zone d'affichage prévue.";
        Fenetre fenetre = (Fenetre) new FenetreSimple();


        fenetre = new DecorateurVertical(fenetre);
        fenetre = new DecorateurCurseurHorizontal(fenetre);
        fenetre = new DecorateurCadre(fenetre);

        fenetre.dessiner();
        System.out.println("Description : " + fenetre.decrire());
    }
}
