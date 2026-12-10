package Analyse;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class IntrospectionSAE {

    public void analyserClasse (Class<?> classe){
        //je commence par afficher le nom de la classe
        System.out.println("Classe :" + classe.getSimpleName());

        //je récup les attributs
        System.out.println("\n Attribut(s) :");

        Field[] attributs = classe.getDeclaredFields();

        for (Field attribut : attributs){
            System.out.println(" - " + attribut.getName() +" : " + attribut.getType().getSimpleName());
        }

        //Je recup les méthodes
        System.out.println("\n Méthodes :");

        Method[] methodes = classe.getDeclaredMethods();

        for (Method methode : methodes) {
            System.out.println(" - " + methode.getName());
        }


    }

}
