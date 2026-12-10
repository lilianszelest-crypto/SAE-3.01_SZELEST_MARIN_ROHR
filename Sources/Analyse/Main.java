package Analyse;
package logo;

public class Main {

    public static void main(String[] args) {

        //IntrospectionSAE TestNUM1 = new IntrospectionSAE();

        //TestNUM1.analyserClasse(Personne.class);

        Class<?> classe = Class.forName("logo.Accessoire");

        System.out.println("classe est trouvée : " + classe.getSimpleName());

    }
}
