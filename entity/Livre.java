package gesproduit.src.entity;

public class Livre {
    private static int compteur;
    private int id;
    private String titre;
    private String auteur;
    private int anneePublication;
    private double prix;

    public Livre() {
        this.id = ++Livre.compteur;
    }

    public Livre(String titre, String auteur, int anneePublication, double prix) {
        this();
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.prix = prix;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public boolean equals(object o) {
        Livre livre=(Livre)o;
        return this.id == livre.getId();
    }
}
