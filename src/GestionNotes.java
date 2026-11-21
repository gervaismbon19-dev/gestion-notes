import java.util.Scanner;

public class GestionNotes {

    static final String[] MATIERES = {"Algorithmique", "Base de données", "Anglais"};
    static final int[] COEFS = {3, 2, 1};

    public static void main(String[] args) {
        //Declaration des constantes
        final double POIDS1 = 0.4, POIDS2 = 0.6;
        final int COEFALGO = 3, COEFBASED = 2, COEFANG = 1;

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
//        System.out.print("==============================\n\t RELEVÉ DE NOTES - L2  \t\n==============================");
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

            moyennes[m] = POIDS1*notes[n-1] + POIDS2*notes[n];
            n++;
        }

        for (int m=0; m< moyennes.length; m++){
            System.out.printf("La moyenne de %s est : %.2f\n",MATIERES[m], moyennes[m]);
        }
//        System.out.printf("Moyenne algo : %.2f", moyennes[0]);

        double moyenneGenerale = 0, sommemoyenne = 0;
        int sommecoef=0;

        for(int m = 0; m < MATIERES.length; m++) {
            sommemoyenne+= moyennes[m] * COEFS[m];
            sommecoef += COEFS[m];
        }
        moyenneGenerale = (double) sommemoyenne / sommecoef;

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