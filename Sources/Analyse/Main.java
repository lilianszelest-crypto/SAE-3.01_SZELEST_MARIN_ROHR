package Analyse;

public class Main {

    public static void main(String[] args) throws ClassNotFoundException {

        //IntrospectionSAE TestNUM1 = new IntrospectionSAE();

        //TestNUM1.analyserClasse(Personne.class);

        Class<?> classe = Class.forName("Personne.class");

        System.out.println("classe est trouvée : " + classe.getSimpleName());

    }
}
