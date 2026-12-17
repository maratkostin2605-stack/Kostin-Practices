package practice08;

public class Professor extends Person {
    private String academicTitle;
    private int publicationsCount;

    public Professor(String fullName, int birthYear, String academicTitle, int publicationsCount) {
        super(fullName, birthYear);
        this.academicTitle = academicTitle;
        this.publicationsCount = Math.max(0, publicationsCount);
    }

    public String getAcademicTitle() {
        return academicTitle;
    }

    public int getPublicationsCount() {
        return publicationsCount;
    }

    @Override
    public String toString() {
        return "Professor{" + super.toString() +
                ", academicTitle='" + academicTitle + "', publicationsCount=" + publicationsCount + "}";
    }
}
