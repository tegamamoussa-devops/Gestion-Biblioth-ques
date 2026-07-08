package gesproduit.src.view;

import java.util.ArrayList;
import java.util.Scanner;

import gesproduit.src.entity.Livre;

public final class MainView {
    private static final Scanner scanner = new Scanner(System.in);

    private MainView() {
    }

    public static void afficherMenuPrincipal() {
        int choix;
        do {
            System.out.println("===== MENU BIBLIOTHEQUE =====");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Afficher tous les livres");
            System.out.println("3. Afficher le(s) livre(s) le(s) plus ancien(s)");
            System.out.println("4. Afficher la valeur totale");
            System.out.println("5. Quitter");
            System.out.println("=============================");
            choix = MainView.saisirEntier("Saisir votre choix : ");
            switch (choix) {
                case 1:
                    MainView.afficherMessage("Ajout d'un livre");
                    break;
                case 2:
                    MainView.afficherMessage("Liste des livres");
                    break;
                case 3:
                    MainView.afficherMessage("Livres les plus anciens");
                    break;
                case 4:
                    MainView.afficherMessage("Valeur totale");
                    break;
                case 5:
                    MainView.afficherMessage("Fin");
                    break;
                default:
                    MainView.afficherMessage("Choix invalide.");
                    break;
            }
        } while (choix != 5);
    }

    public static int saisirEntier(String message) {
        do {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            }
        } while (true);
    }

    public static String saisirChaine(String message) {
        do {
            System.out.print(message);
            String input = scanner.nextLine();
            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }
        } while (true);
    }

    public static double saisirDouble(String message) {
        do {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Valeur invalide. Veuillez réessayer.");
            }
        } while (true);
    }

    public static Livre saisirLivre() {
        String titre = MainView.saisirChaine("Titre : ");
        String auteur = MainView.saisirChaine("Auteur : ");
        int anneePublication = MainView.saisirEntier("Annee de publication : ");
        double prix = MainView.saisirDouble("Prix : ");
        return new Livre(titre, auteur, anneePublication, prix);
    }

    public static void afficherLivres(ArrayList<Livre> livres) {
        if (livres == null || livres.isEmpty()) {
            System.out.println("Vide");
            return;
        }

        for (Livre livre : livres) {
            System.out.println(livre);
        }
    }

    public static void afficherValeurTotale(double valeur) {
        System.out.println("Valeur totale : " + valeur + " €");
    }

    public static void afficherMessage(String message) {
        System.out.println(message);
    }

    public static void fermer() {
        scanner.close();
    }
}
