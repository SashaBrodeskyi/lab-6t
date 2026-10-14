interface Movable {
    void setX(double x);
    void setY(double y);
    double getX();
    double getY();

    void moveTo(double x, double y);
}

class Point implements Movable {
    private double x, y;
    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void setX(double x) {
        this.x = x;
    }
    @Override
    public void setY(double y) {
        this.y = y;
    }
    @Override
    public double getX () {
        return x;
    }
    @Override
    public double getY() {
        return y;
    }
    @Override
    public void moveTo(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

public class Main {
    public static void main(String[] args) {
        Movable point = new Point(2, 3);
        System.out.println(point.getX() + " " + point.getY());

        point.setX(5);
        point.setY(7);
        System.out.println(point.getX() + " " + point.getY());

        point.moveTo(10, 20);
        System.out.println(point.getX() + " " + point.getY());
    }
}
