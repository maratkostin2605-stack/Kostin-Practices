package practice08;

public class Person {
    private String fullName;
    private int birthYear;

    public Person(String fullName, int birthYear) {
        this.fullName = fullName;
        this.birthYear = birthYear;
    }

    public String getFullName() {
        return fullName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public int getAge(int currentYear) {
        return Math.max(0, currentYear - birthYear);
    }

    @Override
    public String toString() {
        return "Person{fullName='" + fullName + "', birthYear=" + birthYear + "}";
    }
}
