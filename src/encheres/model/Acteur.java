package encheres.model;

public class Acteur implements Observer {

    private String  nom;
    private Article article;
    private double  seuil;

    public Acteur(String nom, Article article, double seuil) {
        this.nom     = nom;
        this.article = article;
        this.seuil   = seuil;
        article.addObserver(this);
    }

    @Override
    public void update(double prix) {
        if (prix > seuil) {
            System.out.println("[" + nom + "] ALERTE : prix " + prix
                    + " CFA dépasse le seuil de " + seuil + " CFA");
        } else {
            System.out.println("[" + nom + "] OK : prix " + prix
                    + " CFA est en dessous du seuil de " + seuil + " CFA");
        }
    }

    public double getSeuil() { return seuil; }
    public String getNom()   { return nom;   }
}