package Bridge.Exemple_Modifie;

public abstract class Forme {
    private Couleur color;
    public  Forme( Couleur color){
        this.color = color;

     }
     abstract public void colorier();
}
