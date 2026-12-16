package Bridge.Exemple_Cours;

import Bridge.Exemple_Modifie.Couleur;

public abstract class Forme {
    private Couleur color;
    public  Forme( Bridge.Exemple_Cours.Couleur color2){
        this.color = color2;

     }
     public Forme(Bridge.Exemple_Cours.Couleur color2) {
        //TODO Auto-generated constructor stub
    }
     abstract public void colorier();

}
