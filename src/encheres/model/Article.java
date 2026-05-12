package encheres.model;

import java.util.ArrayList;
import java.util.List;

public class Article {

    private String nom;
    private double prix;
    private List<Observer> observers = new ArrayList<>();

    public Article(String nom, double prixInitial) {
        this.nom  = nom;
        this.prix = prixInitial;
    }

    public double getPrix() { return prix; }
    public String getNom()  { return nom;  }

    public void plusCher() {
        prix += 100;
        notifyObservers();
    }

    public void moinsCher() {
        prix -= 100;
        notifyObservers();
    }

    public void addObserver(Observer o)    { observers.add(o);    }
    public void removeObserver(Observer o) { observers.remove(o); }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(prix);
        }
    }
}