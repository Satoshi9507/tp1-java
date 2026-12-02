package geometrie;

public class Cercle extends Forme{
    // Cercle ne peux pas herite de la classe Rectangle, car il possède pas les attribut d'un rectangle
    // un cercle ne possède pas de longueur ni de largeur , tandis qu'un carré oui
    private double rayon ;
    private final Point centre;

    public Cercle(double rayon, Point centre){
        this.rayon = rayon;
        this.centre = new Point();
        ;
    }
    @Override
    public double calculerAire() {
        return Math.PI* rayon;
    }
    @Override
    public double  calculerPerimetre() {
        return 2*Math.PI* rayon;
    }
}
