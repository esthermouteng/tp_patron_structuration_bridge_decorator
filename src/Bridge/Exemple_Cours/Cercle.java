package Bridge.Exemple_Cours;

public class Cercle extends Forme {
    public Cercle(Couleur color){
        super(color);
    }
    public void colorier(){
        System.out.println("Rectangle field with");
        couleur.RemplirCouleur();
    } 

}
