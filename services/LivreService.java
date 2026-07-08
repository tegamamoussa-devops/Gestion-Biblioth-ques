package gesproduit.src.services;

import java.util.ArrayList;

import gesproduit.src.entity.Livre;

public final class LivreService {
    private static ArrayList<Livre> collection = new ArrayList<Livre>();

    private LivreService() {

    }

    public static void initialize() {
        collection = new ArrayList<Livre>();
    }

    public static boolean ajouterLivre(Livre livre) {
        if (livre == null) {
            return false;
        }

        if (livre.getAnneePublication() > java.time.Year.now().getValue()) {
            return false;
        }

        if (livre.getPrix() < 0) {
            return false;
        }

        int prochainId = collection.size() + 1;
        livre.setId(prochainId);
        collection.add(livre);
        return true;
    }

    public static ArrayList<Livre> getAllLivres() {
        return collection;
    }

    public static ArrayList<Livre> getLivresPlusAnciens() {
        if (collection.isEmpty()) {
            return new ArrayList<Livre>();
        }

        int anneeMin = collection.get(0).getAnneePublication();
        for (Livre livre : collection) {
            if (livre.getAnneePublication() < anneeMin) {
                anneeMin = livre.getAnneePublication();
            }
        }

        ArrayList<Livre> resultats = new ArrayList<Livre>();
        for (Livre livre : collection) {
            if (livre.getAnneePublication() == anneeMin) {
                resultats.add(livre);
            }
        }

        return resultats;
    }

    public static double getValeurTotale() {
        double total = 0;
        for (Livre livre : collection) {
            total += livre.getPrix();
        }
        return total;
    }
}
