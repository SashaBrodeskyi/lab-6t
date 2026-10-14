interface GPS {
    double[] getCoordinates();
}

interface Cellular {
    void makeCall();
    void receiveCall();
}

class Smartphone implements GPS, Cellular {
    private double x, y;
    Smartphone(double x, double y) {
        this.x = x;
        this.y = y;
    }
    @Override
    public double[] getCoordinates() {
        double[] array = {x, y};
        return array;
    }

    @Override
    public void makeCall() {
        System.out.println("The phone is calling");
    }

    @Override
    public void receiveCall() {
        System.out.println("The phone is ringing");
    }
}

public class Main {
    public static void main(String[] args) {
        Smartphone phone1 = new Smartphone(41.40338, 2.17403);

        double[] coordinates = phone1.getCoordinates();
        for (double cooridinate: coordinates){
            System.out.println(cooridinate);
        }

        phone1.makeCall();
        phone1.receiveCall();
    }
}
