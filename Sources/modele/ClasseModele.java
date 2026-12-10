package modele;

import java.util.List;

public class ClasseModele {

    private final String nom;
    private final List<String> attributs;
    private final List<String> constructeurs;
    private final List<String> methodes;

    public ClasseModele(String nom, List<String> attributs, List<String> constructeurs, List<String> methodes) {
        this.nom = nom;
        this.attributs = attributs;
        this.constructeurs = constructeurs;
        this.methodes = methodes;
    }

    public String getNom() {
        return nom;
    }

    public List<String> getAttributs() {
        return attributs;
    }

    public List<String> getConstructeurs() {
        return constructeurs;
    }

    public List<String> getMethodes() {
        return methodes;
    }
}
