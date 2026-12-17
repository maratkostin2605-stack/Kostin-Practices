package practice08;

import java.util.Locale;

public class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Developer{%s, language='%s'}",
                super.toString(), programmingLanguage);
    }
}
