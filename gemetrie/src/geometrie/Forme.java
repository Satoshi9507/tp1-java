package geometrie;

public abstract class Forme{
    private Point position;
    public Forme(){
        this.position = new Point();
    }
    public Forme(Point position){
        this.position = new Point();
    }
    public abstract double calculerAire();
    public abstract double calculerPerimetre() ;
}