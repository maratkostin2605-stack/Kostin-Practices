package practice08;

import java.util.Locale;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, double weight, boolean isIndoor) {
        super(name, age, weight);
        this.isIndoor = isIndoor;
    }

    public String purr() {
        return getName() + " муркоче: мррр...";
    }

    public boolean isIndoor() {
        return isIndoor;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Cat{%s, isIndoor=%s}", super.toString(), isIndoor);
    }
}
