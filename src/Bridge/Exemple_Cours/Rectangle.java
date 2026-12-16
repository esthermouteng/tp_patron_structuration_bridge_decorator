package Bridge.Exemple_Cours;

import Bridge.Exemple_Modifie.Couleur;

public class Rectangle extends Forme {
    
    public Rectangle(Couleur color){
        super(color);
    }
    public void colorier(){
        System.out.println("Rectangle field with");
        couleur.RemplirCouleur();
    } 

}
