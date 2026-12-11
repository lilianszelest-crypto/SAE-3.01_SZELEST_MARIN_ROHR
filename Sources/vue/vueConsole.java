package vue;

import modele.ClasseModele;
import modele.PackageModele;

public class vueConsole {
    public void afficher(PackageModele modele){
        System.out.println("\n======== Analyse du Package ========\n");
        for (ClasseModele classe : modele.getClasses()){

            System.out.println("Classe : " + classe.getNom() + "\n");

            System.out.println("Attributs :");
            for(String attribut : classe.getAttributs()){
                System.out.println(" - " + attribut);
            }


            System.out.println("\n Constructeurs :");
            for(String constructeur : classe.getConstructeurs()){
                System.out.println(" - " + constructeur);
            }


            System.out.println("\n Méthodes :");
            for(String methode : classe.getMethodes()){
                System.out.println(" - " + methode);
            }

        }
        System.out.println("Nombres de classes trouvées : " + modele.getClasses().size());
    }
}
