class Car implements Comparable {
    private int price;
    private int year;
    private int horsePower;

    Car(int price, int year, int horsePower){
        this.price = price;
        this.year = year;
        this.horsePower = horsePower;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getHorsePower() {
        return horsePower;
    }

    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }

    @Override
    public int compareTo(Object other) {
        Car otherCar = (Car) other;
        int priceCompare = otherCar.price - this.price;
        if (priceCompare != 0) {
            return priceCompare;
        }

        int yearCompare = this.year - otherCar.year;
        if (yearCompare != 0) {
            return yearCompare;
        }

        return this.horsePower - otherCar.horsePower;
    }
}

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car(20000, 2020, 100);
        Car car2 = new Car(19000, 2020, 100);
        Car car3 = new Car(20000, 2021, 100);
        Car car4 = new Car(20000, 2020, 150);
        Car car5 = new Car(20000, 2020, 100);
        Car car6 = new Car(21000, 2020, 100);
        Car car7 = new Car(20000, 2019, 100);
        Car car8 = new Car(19000, 2021, 180);

        System.out.println(car1.compareTo(car2));
        System.out.println(car1.compareTo(car3));
        System.out.println(car1.compareTo(car4));
        System.out.println(car1.compareTo(car5));
        System.out.println(car1.compareTo(car6));
        System.out.println(car1.compareTo(car7));
        System.out.println(car1.compareTo(car8));
    }
}
