package practice10;

public class PositiveNumberValidator implements DataValidator {
    @Override
    public boolean isValid(String input) {
        if (!DataValidator.isNotNullOrBlank(input)) {
            return false;
        }
        try {
            double value = Double.parseDouble(input.trim().replace(',', '.'));
            return Double.isFinite(value) && value > 0.0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }
}
