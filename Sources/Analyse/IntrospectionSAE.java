package Analyse;
import modele.PackageModele;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;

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

    public PackageModele analyserPackage(String nomPackage){

        //Je change les . par des / pour le chemin
        String chemin = nomPackage.replace('.', '/');

        //Récupérer le dossier du package depuis le classpath
        URL ressource = IntrospectionSAE.class.getClassLoader().getResource(chemin);

        if (ressource == null) {
            System.out.println("Package introuvable : " + nomPackage);
            return null;
        }

        File dossier = new File(ressource.getPath());

        //Je récup les fichier du dossier
        File[] fichiers = dossier.listFiles();

        if (fichiers == null) {
            System.out.println("Ya pas de package ?????!!!!!");
            return null;
        }

        //si ya un package :

        for (File fichier : fichiers) {

            if (fichier.getName().endsWith(".class")) {

                //je récup le nom de la classe sans l'extension :
                String nomClasse = fichier.getName();
                nomClasse = nomClasse.substring(0, nomClasse.length() - ".class".length());

                try {
                    //d'abbord on charge la classe :
                    Class<?> classe = Class.forName(nomPackage + "." + nomClasse);


                    //j'utilise la méthode du dessus
                    analyserClasse(classe);

                } catch (ClassNotFoundException e) {
                    System.out.println("Classe introuvable zebi : " + nomClasse);

                }
            }
        }
        return null;
    }

}



















