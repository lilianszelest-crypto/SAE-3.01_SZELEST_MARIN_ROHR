package Analyse;

import modele.ClasseModele;
import modele.PackageModele;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class IntrospectionSAE {

    public ClasseModele analyserClasse(Class<?> classe) {

        //adaptation avec des Liste pour la classe modèle
        List<String> attributs = new ArrayList<>();

        for (Field attribut : classe.getDeclaredFields()) {
            attributs.add(attribut.getName() + " : " + attribut.getType().getSimpleName());
        }

        List<String> constructeurs = new ArrayList<>();

        for (Constructor<?> constructeur : classe.getDeclaredConstructors()) {
            constructeurs.add(constructeur.toString());
        }

        List<String> methodes = new ArrayList<>();

        for (Method methode : classe.getDeclaredMethods()) {
            methodes.add(methode.getName());
        }

        return new ClasseModele(classe.getSimpleName(), attributs, constructeurs, methodes);
    }


    public PackageModele analyserPackage(String nomPackage) {

        //Je change les . par des / pour le chemin
        String chemin = nomPackage.replace('.', '/');
        //Je recup l'URL
        URL ressource = getClass().getClassLoader().getResource(chemin);

        if (ressource == null) {
            throw new IllegalArgumentException("Le Package introuvable chef : " + nomPackage);
        }

        File[] fichiers = new File(ressource.getPath()).listFiles();

        if (fichiers == null) {
            throw new IllegalStateException("Impossible de lire le package chef : " + nomPackage);
        }

        PackageModele modele = new PackageModele();

        for (File fichier : fichiers) {

            if (fichier.getName().endsWith(".class")) {

                String nomClasse = fichier.getName().replace(".class", "");

                try {
                    Class<?> classe = Class.forName(nomPackage + "." + nomClasse);

                    modele.ajouterClasse(analyserClasse(classe));
                } catch (ClassNotFoundException e) {

                    throw new IllegalStateException("Classe introuvable : " + nomClasse, e);
                }
            }
        }

        return modele;
    }
}





















