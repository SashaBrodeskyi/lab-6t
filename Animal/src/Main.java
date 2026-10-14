import Animals.*;

public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Boby");
        Cat cat1 = new Cat("Whity");

        System.out.println(dog1.makeSound());
        System.out.println(cat1.makeSound());
    }
}
