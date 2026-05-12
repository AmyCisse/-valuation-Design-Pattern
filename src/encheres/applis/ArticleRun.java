package encheres.applis;

import encheres.model.Article;
import encheres.model.Acteur;
import java.util.Random;

public class ArticleRun {

    public static void main(String[] args) throws InterruptedException {

        Article telephone = new Article("Téléphone", 50000);

        Acteur consommateur = new Acteur("Alice",         telephone, 55000);
        Acteur organisme    = new Acteur("BureauPrix",    telephone, 60000);
        Acteur investisseur = new Acteur("FondInvestiss", telephone, 70000);

        Random rand = new Random();

        for (int i = 0; i < 20; i++) {
            if (rand.nextInt(10) < 7) {
                telephone.plusCher();
            } else {
                telephone.moinsCher();
            }
            Thread.sleep(3000);
        }
    }
}