package controleur;

import Analyse.IntrospectionSAE;
import modele.PackageModele;
import vue.vueConsole;

import java.io.File;
import java.nio.file.Path;

public class Controleur {
    private IntrospectionSAE analyseur;
    private vueConsole vue;

    public Controleur(){
        analyseur = new IntrospectionSAE();
        vue = new vueConsole();
    }

    public void lancerAnalyse(String nomPackage){
        try {
            PackageModele modele = analyseur.analyserPackage(nomPackage);
            vue.afficher(modele);
        } catch (Exception e){
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
