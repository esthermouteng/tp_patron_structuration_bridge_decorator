package Composite.Exemple_Cours;

public class DecorateurDiminuerLuminosite extends DecorateurFenetre {
    public DecorateurDiminuerLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        diminuerLuminosite();
    }

    @Override
    public String decrire() {
        return super.decrire() + ", luminosité réduite";
    }

    public void diminuerLuminosite() {
        System.out.println("Diminution de la luminosité de la fenêtre.");
    }

}
