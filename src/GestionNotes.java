import java.util.Scanner;

public class GestionNotes {

    static final String[] MATIERES = {"Algorithmique", "Base de données", "Anglais"};
    static final int[] COEFS = {3, 2, 1};

    static double POIDS1 = 0.4, POIDS2 = 0.6;

    static double moyenneMatiere(double devoir, double examen){
            double moyenne=0;
            moyenne = POIDS1 * devoir + POIDS2 * examen;
            return moyenne;
    };

    static double moyenneGenerale(double[] moyennesMatieres){
        double moyennegenerale =0;
        double sommemoyenne = 0, sommecoef =0;
        for (int i = 0; i < moyennesMatieres.length; i++){
            sommemoyenne+= moyennesMatieres[i] * COEFS[i];
            sommecoef += COEFS[i];
        };
        moyennegenerale = (double) sommemoyenne / sommecoef;
        return  moyennegenerale;
    };
    public static void main(String[] args) {

//        Declaration des coefficients
        int sommeCoef;

        // Creation de la classe double moyenne
        double[] moyennes = new double[MATIERES.length];

        //Declation des variables
        double [] notes = new double[MATIERES.length*2];

        double moy;
        double moyenneAglo = 0, moyenneBase = 0, moyenneAng = 0, moyenneGen = 0;

        Scanner clavier = new Scanner(System.in);

//        Etape 1: En-tete de l'etudiant

        System.out.println("==============================");
        System.out.println("     RELEVÉ DE NOTES - L2    ");
        System.out.println("==============================");

//        Etape 2: Déclaration des variables et Lecture au clavier

        System.out.print("Prénom : ");
        String prenom = clavier.nextLine();

        System.out.print("Nom : ");
        String nom = clavier.nextLine();

        System.out.print("Matricule : ");
        String matricule = clavier.nextLine();

//       5 - Saisie des 3 notes
//        System.out.println("\n===================================");
//        System.out.println("\n   Entrez vos differentes notes    ");

        int n = 0;
        for(int m = 0; m < MATIERES.length; m++) {

            System.out.printf("%s, note de devoir: ", MATIERES[m]);
            notes[n] = clavier.nextDouble();
            n++;
            System.out.printf("%s, note d'examen: ", MATIERES[m]);
            notes[n] = clavier.nextDouble();

            moyennes[m] = moyenneMatiere(notes[n-1],notes[n]);
            n++;
        }

        for (int m=0; m< moyennes.length; m++){
            System.out.printf("La moyenne de %s est : %.2f\n",MATIERES[m], moyennes[m]);
        }
//        System.out.printf("Moyenne algo : %.2f", moyennes[0]);

//        Appel de la fonction moyenne generale
        double moyenneGenerale = 0;
        moyenneGenerale = moyenneGenerale(moyennes);

        System.out.printf("La moyenne générale est : %.2f" ,moyenneGenerale);

//        Affichage apres la saisie de toutes les imformations sur l'etudiant

//        System.out.printf("Etudiant : %s %s (%d ans)\nMatricule : %s", prenom, nom, age, matricule);
//        System.out.println("\nEtudiant : " + prenom + " " + nom + "\nMatricule : " + matricule);
//
//        System.out.println("-----------------------------");
//        System.out.printf("Algorithmique (coef %d)    : %.2f\n", COEFALGO, moyenneAglo);
//        System.out.printf("Base de données (coef %d)  : %.2f\n", COEFBASED, moyenneBase);
//        System.out.printf("Anglais (coef %d)          : %.2f\n", COEFANG, moyenneAng);
//        System.out.println("-----------------------------");
//        System.out.printf("Moyenne générale       : %.2f / 20", moyenneGen);
        
    }
}