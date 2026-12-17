package practice08;

import java.util.Locale;

public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, double weight, String breed) {
        super(name, age, weight);
        this.breed = breed;
    }

    public String fetchStick() {
        return getName() + " приносить палицю!";
    }

    public String getBreed() {
        return breed;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Dog{%s, breed='%s'}", super.toString(), breed);
    }
}
