package practice09;

import java.util.Arrays;

public class MedicalRecord {
    private final String patientId;
    private String fullName;
    private int bloodGroup;
    private boolean rhPositive;
    private String[] allergies;

    public MedicalRecord(String patientId, String fullName, int bloodGroup,
                         boolean rhPositive, String[] allergies) {
        this.patientId = patientId;
        this.fullName = (fullName == null || fullName.isBlank()) ? "Невідомий пацієнт" : fullName;
        this.bloodGroup = (bloodGroup >= 1 && bloodGroup <= 4) ? bloodGroup : 1;
        this.rhPositive = rhPositive;
        setAllergies(allergies);
    }

    public void setAllergies(String[] allergies) {
        if (allergies == null || allergies.length == 0) {
            this.allergies = new String[0];
            return;
        }
        this.allergies = Arrays.copyOf(allergies, allergies.length);
    }

    public String[] getAllergies() {
        return Arrays.copyOf(this.allergies, this.allergies.length);
    }

    public boolean hasAllergyTo(String substance) {
        if (substance == null || substance.isBlank() || allergies == null) {
            return false;
        }
        for (String item : allergies) {
            if (item != null && item.equalsIgnoreCase(substance.trim())) {
                return true;
            }
        }
        return false;
    }

    private String formatBloodGroup() {
        String label;
        switch (bloodGroup) {
            case 1:
                label = "I (0)";
                break;
            case 2:
                label = "II (A)";
                break;
            case 3:
                label = "III (B)";
                break;
            case 4:
                label = "IV (AB)";
                break;
            default:
                label = "I (0)";
                break;
        }
        return label + (rhPositive ? " Rh+" : " Rh-");
    }

    public String getPatientId() {
        return patientId;
    }

    public String getFullName() {
        return fullName;
    }

    public int getBloodGroup() {
        return bloodGroup;
    }

    public boolean isRhPositive() {
        return rhPositive;
    }

    @Override
    public String toString() {
        String allergiesText = (allergies.length == 0) ? "відсутні" : Arrays.toString(allergies);
        return "MedicalRecord{id='" + patientId + "', name='" + fullName +
                "', blood='" + formatBloodGroup() + "', allergies=" + allergiesText + "}";
    }
}
