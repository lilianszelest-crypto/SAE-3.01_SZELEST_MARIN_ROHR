package modele;

import java.util.ArrayList;
import java.util.List;

public class PackageModele {

    private final List<ClasseModele> classes = new ArrayList<>();

    public void ajouterClasse(ClasseModele classe) {
        classes.add(classe);
    }

    public List<ClasseModele> getClasses() {
        return classes;
    }
}
