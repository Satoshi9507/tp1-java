
package geometrie;
public class Point{
    private double x;
    private double y;

    public Point() {
        this(0.0, 0.0);
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void translater(double dx, double dy) {
        x = x+dx;
        y = y+dy;
    }

    public double distance(Point autre) {
        // TODO : Math.hypot(autre.x - this.x, autre.y - this.y)
        double p = Math.hypot( autre.x - this.x, autre.y - this.y );
        return  p;
    }
    // getters setters
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public String toString() {
            return ("(" + x + ") ,(" + y +")");
    }
}