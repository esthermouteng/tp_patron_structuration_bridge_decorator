package Composite.Exemple_Modifie;

public class DecorateurVertical extends DecorateurFenetre {
    public DecorateurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurVertical();
    }

    @Override
    public String decrire() {
        return super.decrire() + ", avec curseur vertical";
    }

    public void dessinerCurseurVertical() {
        System.out.println("Ajout d'un curseur de défilement vertical.");
    }

}
