package Composite.Exemple_Cours;

public abstract class DecorateurFenetre implements Fenetre {
    protected Fenetre fenetreDecoree;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetreDecoree = fenetre;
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
