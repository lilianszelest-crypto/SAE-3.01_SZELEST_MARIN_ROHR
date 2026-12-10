package ReneLaTaupe;


import ReneLaTaupe.MyImage;
import ReneLaTaupe.src.ReneLaTaupe;

public class Main
{
   
    public static void main(String args[])
    {
        ReneLaTaupe l = new ReneLaTaupe();
        MyImage i = l.getLogo();
        
        i.paintOver("img/Sunglasses.png", 255,76);
        i.paintOver("img/Chapeau.png", 280,40);
        
        i.display();  // Permet l'affichage dans une fenetre de l'image associee
        
    }
        
}