package Composite.Exemple_Modifie;

import Composite.Exemple_Cours.Fenetre;

public abstract class DecorateurFenetre implements Fenetre {
    protected Fenetre fenetreDecoree;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetreDecoree = fenetre;
    }

    public DecorateurFenetre(Composite.Exemple_Modifie.Fenetre fenetre) {
        //TODO Auto-generated constructor stub
    }

    @Override
    public void dessiner() {
        if (fenetreDecoree != null) {
            fenetreDecoree.dessiner();
        }
    }

    @Override
    public String decrire() {
        return (fenetreDecoree != null) ? fenetreDecoree.decrire() : "";
    }

}
