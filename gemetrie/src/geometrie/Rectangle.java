package geometrie;

import java.awt.*;

public class Rectangle extends Forme{
    private double longueur;
    private double largeur;
    private Point origine;

    public Rectangle(double longueur, double largeur) {
        this(longueur, largeur, new Point(0, 0));
    }

    public Rectangle(double longueur, double largeur, Point origine) {
        setLongueur(longueur);
        setLargeur(largeur);
        this.origine = (origine != null) ? new Point(origine.getX(), origine.getY()) : new Point(0, 0);

    }

    public void setLongueur(double longueur) {
        if (longueur <= 0) {
            throw new IllegalArgumentException("La longueur doit être strictement positive.");
        }
        this.longueur = longueur;
    }
    public void setLargeur(double largeur) {
        if (largeur <= 0) {
            throw new IllegalArgumentException("La longueur doit être strictement positive.");
        }
        this.largeur = largeur;
    }

    public double getLongueur() {
        return longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    // elle doit retourner une copie pour eviter de perdre la valeur si on change dans une autre classe
    public Point getOrigine() {
        return origine;
    }

    public void setOrigine(Point origine) {
        this.origine = origine;
    }

    // TODO : compléter setLargeur, redimensionner, getters/setters (avec copie défensive de Point)
    public  void redimentionner(double nouvelleLongueur, double nouvelleLargeur){
        setLargeur(nouvelleLargeur);
        setLongueur(nouvelleLongueur);
    }
    @Override
    public double calculerAire() {
        return longueur * largeur;
    }
    @Override
    public double  calculerPerimetre() {
        return 2* (longueur + largeur);
    }
    public int comparerAires( Rectangle r){
        if(calculerAire()> r.calculerAire()){
            return 1;
        }
        else if (calculerAire() < r.calculerAire()){
            return -1;
        }
        else{
            return 0;
        }
    }


}

