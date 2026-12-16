package Composite.Exemple_Cours;

public class DecorateurAugmenterLuminosite extends DecorateurFenetre {
    public DecorateurAugmenterLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        augmenterLuminosite();
    }

    @Override
    public String decrire() {
        return super.decrire() + ", luminosité augmentée";
    }

    public void augmenterLuminosite() {
        System.out.println("Augmentation de la luminosité de la fenêtre.");
    }
}




