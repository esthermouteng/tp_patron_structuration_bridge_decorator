package Composite.Exemple_Modifie;


public class DecorateurCadre extends DecorateurFenetre implements Composite.Exemple_Modifie.Fenetre {
    public DecorateurCadre(Fenetre fenetreDecoree) {
        super(fenetreDecoree);
    }

    @Override
    public void dessiner() {
        tracerCadre();
        super.dessiner();
    }

    @Override
    public String decrire() {
        return super.decrire() + ", encadrée";
    }

    public void tracerCadre() {
        System.out.println("  -> Tracé d'un cadre autour de la fenêtre.");
     

}
}
