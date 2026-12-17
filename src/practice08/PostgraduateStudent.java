package practice08;

public class PostgraduateStudent extends StudentUser {
    private String thesisTopic;
    private String supervisorName;

    public PostgraduateStudent(int id, String email, String groupCode, double gpa,
                               String thesisTopic, String supervisorName) {
        super(id, email, groupCode, gpa);
        this.thesisTopic = thesisTopic;
        this.supervisorName = supervisorName;
    }

    public boolean isEligibleForDefense() {
        return getGpa() >= 85.0 && thesisTopic != null && !thesisTopic.isBlank();
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    public String getSupervisorName() {
        return supervisorName;
    }

    @Override
    public String toString() {
        return "PostgraduateStudent{" + super.toString() +
                ", thesisTopic='" + thesisTopic + "'" +
                ", supervisor='" + supervisorName + "'" +
                ", eligibleForDefense=" + isEligibleForDefense() + "}";
    }
}
