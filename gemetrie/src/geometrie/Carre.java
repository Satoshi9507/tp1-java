package geometrie;

public class Carre extends Rectangle{

    public Carre(double cote) {
        super(cote,cote);
    }
    public Carre( double cote, Point origine){
        super(cote,cote,origine);
    }

    public void setLongueur(double longueur) {
        if (longueur <= 0) {
            throw new IllegalArgumentException("La longueur doit être strictement positive.");
        }
        this.setLongueur(longueur);;
    }
    public void setLargeur(double largeur) {
        if (largeur <= 0) {
            throw new IllegalArgumentException("La longueur doit être strictement positive.");
        }
        this.setLargeur(largeur);
    }
    public void setCote(double cote) {
        if (cote <= 0) {
            throw new IllegalArgumentException("La longueur doit être strictement positive.");
        }
        setLargeur(cote);
        setLongueur(cote);
    }



}
