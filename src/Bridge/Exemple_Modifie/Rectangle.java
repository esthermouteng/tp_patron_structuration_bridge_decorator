package Bridge.Exemple_Modifie;

public class Rectangle extends Forme {
    
    public Rectangle(Couleur color){
        super(color);
    }
    public void colorier(Couleur coleur){
        System.out.println("Rectangle field with");
        
        coleur.RemplirCouleur();
    }

}
