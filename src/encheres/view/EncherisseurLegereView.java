package encheres.view;

import encheres.model.ArticleAVendre;
import encheres.model.Observer;

import javax.swing.*;
import java.awt.*;

public class EncherisseurLegereView extends JFrame {
    private JLabel labelNom, labelPrix;
    private JTextField champMise;
    private JButton boutonEncherir;

    public EncherisseurLegereView(String nomArticle) {
        super("Enchères – " + nomArticle);
        labelNom = new JLabel(nomArticle, SwingConstants.CENTER);
        labelPrix = new JLabel("Prix : --", SwingConstants.CENTER);
        champMise = new JTextField(8);
        boutonEncherir = new JButton("Enchérir");

        JPanel bas = new JPanel();
        bas.add(champMise);
        bas.add(boutonEncherir);

        add(labelNom, BorderLayout.NORTH);
        add(labelPrix, BorderLayout.CENTER);
        add(bas, BorderLayout.SOUTH);
        pack();
        setVisible(true);
    }

    public void setPrix(double prix) {
        labelPrix.setText("Prix actuel : " + prix + " CFA");
    }

    public JButton getBoutonEncherir() {
        return boutonEncherir;
    }

    public JTextField getChampMise() {
        return champMise;
    }
}