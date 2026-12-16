package Bridge.Exemple_Modifie;

public class Cercle extends Forme {
    public Cercle(Couleur color){
        super(color);
    }
    public void colorier(){
        System.out.println("Rectangle field with");
        couleur.RemplirCouleur();
    }

}
