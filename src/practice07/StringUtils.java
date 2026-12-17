package practice07;

public class StringUtils {
    private StringUtils() {
    }

    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        String cleaned = s.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String reverse(String s) {
        if (s == null) {
            return null;
        }
        return new StringBuilder(s).reverse().toString();
    }

    public static int countVowels(String s) {
        if (s == null) {
            return 0;
        }
        String vowels = "aeiouyаеєиіїоуюяAEIOUYАЕЄИІЇОУЮЯ";
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (vowels.indexOf(s.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    public static String maskCardNumber(String cardNumber) {
        if (cardNumber == null) {
            return null;
        }
        String digitsOnly = cardNumber.replaceAll("\\D", "");
        if (digitsOnly.length() <= 4) {
            return cardNumber;
        }
        String lastFour = digitsOnly.substring(digitsOnly.length() - 4);
        StringBuilder masked = new StringBuilder();
        int totalDigits = digitsOnly.length();
        for (int i = 0; i < totalDigits - 4; i++) {
            masked.append('*');
            if ((i + 1) % 4 == 0) {
                masked.append(' ');
            }
        }
        masked.append(lastFour);
        return masked.toString();
    }
}
