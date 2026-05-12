package encheres.model;

import java.time.LocalDate;

public class ArticleAVendre extends Article {
    private LocalDate dateFermeture;
    private String meilleurEncherisseur;

    public ArticleAVendre(String nom, double prixInit, LocalDate dateFermeture) {
        super(nom, prixInit);
        this.dateFermeture = dateFermeture;
        this.meilleurEncherisseur = "Aucun";
    }

    // Incrémentation directe + UNE SEULE notification
    public void inc(int enPlus, String nomEncherisseur) {
        int prix = enPlus;  // accès direct car protected dans Article
        meilleurEncherisseur = nomEncherisseur;
        notifyObservers();
    }

    public String getMeilleurEncherisseur() { return meilleurEncherisseur; }
    public LocalDate getDateFermeture()     { return dateFermeture; }
    public boolean estOuvert()              { return LocalDate.now().isBefore(dateFermeture); }
}
