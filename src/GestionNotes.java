import java.util.Scanner;

public class GestionNotes {
    // Declaration des constantes
    static final String[] MATIERES = {"Algorithmique", "Base de données", "Anglais"};
    static final int[] COEFS = {3, 2, 1};
    static double POIDS1 = 0.4, POIDS2 = 0.6;
    static double NOTE_MIN = 0, NOTE_MAX = 20;
    static double SEUIL_ADMIS = 10;

    //Declaration des fonctions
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

    static double lireNote(Scanner clavier, String question){
        double notes;

        do{
            System.out.print(question);
            notes = clavier.nextDouble();
            if(notes < NOTE_MIN || notes > NOTE_MAX){
                System.out.println("Une note est comprise entre 0 et 20");
            }
        }while (notes < NOTE_MIN || notes > NOTE_MAX);

        return notes;
    };

    //Calcul de la mention

    static String mention (double moyenne){

        if(moyenne < 10 ){
            return "Ajourné";

        } else if (moyenne >= 10 && moyenne < 12) {
            return "Passable";

        } else if (moyenne >= 12 && moyenne <14) {
            return "Assez Bien";

        } else if (moyenne >= 14 && moyenne < 16) {
            return "Bien";

        }else {
            return "Tres Bien";
        }

    };

    public static void main(String[] args) {


        // Creation de la classe double moyenne
        double[] moyennes = new double[MATIERES.length];

        //Declation des variables
        double [] notes = new double[MATIERES.length*2];

        double moy;
        double moyenneAglo = 0, moyenneBase = 0, moyenneAng = 0, moyenneGen = 0;

        Scanner clavier = new Scanner(System.in);

//        double note = lireNote(clavier,"Entrez une note : \t");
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

            System.out.printf("%s, note de devoir\n", MATIERES[m]);
            notes[n] = lireNote(clavier,"Note : \t");
            n++;
            System.out.printf("%s, note d'examen\n", MATIERES[m]);
            notes[n] = lireNote(clavier,"Note : \t");

            moyennes[m] = moyenneMatiere(notes[n-1],notes[n]);
            n++;
            System.out.print("\n");
        }

        // Rajout de la mention
        for (int m=0; m< moyennes.length; m++){
            System.out.printf("La moyenne de %s est : %.2f / 20\n",MATIERES[m], moyennes[m]);
        }
//        System.out.printf("Moyenne algo : %.2f", moyennes[0]);

//        Appel de la fonction moyenne generale
        double moyenneGenerale = 0;
        moyenneGenerale = moyenneGenerale(moyennes);
        String mention = mention(moyenneGenerale);

        System.out.printf("La moyenne générale est : %.2f / 20, %s" ,moyenneGenerale, mention);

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