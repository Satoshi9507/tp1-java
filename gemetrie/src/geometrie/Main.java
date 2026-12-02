package geometrie;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Création des points
        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);

        System.out.println("Dist p1-p2 = " + p1.distance(p2));


        p1.translater(2, -1);
        System.out.println("p1  = " + p1);
        Point p3 = new Point();
        p3.translater(3, 4);
        System.out.println("p3  = " + p3);
        System.out.println("Dist p3 = " + p3.distance(new Point()));


        ArrayList<Forme> formes = new ArrayList<>();
        formes.add(new Rectangle(4, 3));
        formes.add(new Carre(5));
        formes.add(new Cercle(2,new Point(0,0)));
        formes.add(new Triangle(3, 4, 5, new Point(0,0)));

    }
    public double aire(ArrayList<Forme> formes){
        double f_total = 0 ;
        for( int i = 0 ; i < formes.size() ; i++){
            f_total = f_total + formes.get(i).calculerAire();
        }
        return f_total;


    }
    // oublie de la fonction rechercher de la forme d'air maximal
    public double recherche(ArrayList<Forme> formes){
        for( int i = 0 ; i < formes.size() ; i++){

        }
    }
    public double comptage( double limite, ArrayList<Forme> formes){
        int count = 0;
        for( int i = 0 ; i < formes.size() ; i++){
            if( formes.get(i).calculerAire() < limite){
                count++;
            }
        }
        return count;
    }
}