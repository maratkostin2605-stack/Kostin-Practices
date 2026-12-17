package practice10;

public interface DataValidator {
    boolean isValid(String input);

    default String validateOrDefault(String input, String fallback) {
        return isValid(input) ? input : fallback;
    }

    static boolean isNotNullOrBlank(String s) {
        return s != null && !s.isBlank();
    }
}
