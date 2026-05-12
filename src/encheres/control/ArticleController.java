package encheres.control;

import encheres.model.ArticleAVendre;
import encheres.model.Observer;
import encheres.view.EncherisseurLegereView;

public class ArticleController implements Observer {
    private ArticleAVendre article;
    private EncherisseurLegereView vue;
    private String nomEncherisseur;

    public ArticleController(ArticleAVendre a, EncherisseurLegereView v,
                             String nomEncherisseur) {
        this.article = a; this.vue = v;
        this.nomEncherisseur = nomEncherisseur;
        a.addObserver(this);

        v.getBoutonEncherir().addActionListener(e -> {
            try {
                int mise = Integer.parseInt(v.getChampMise().getText().trim());
                if (article.estOuvert()) article.inc(mise, nomEncherisseur);
            } catch (NumberFormatException ex) { /* ignorer */ }
        });
    }

    @Override
    public void update(double prix) {
        vue.setPrix(prix);
    }
}

