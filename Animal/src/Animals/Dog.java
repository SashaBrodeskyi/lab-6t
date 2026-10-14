package Animals;

public class Dog extends Animal{
    public Dog(String name) {
        super(name);
    }

    public String makeSound() {
        return("Bark! Bark!");
    }
}
