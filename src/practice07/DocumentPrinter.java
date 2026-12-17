package practice07;

import java.util.Locale;

public class DocumentPrinter {
    public void print(String message) {
        System.out.println(message);
    }

    public void print(int number) {
        System.out.println("[INT]: " + number);
    }

    public void print(double number, int decimals) {
        int safeDecimals = Math.max(0, decimals);
        String format = "%." + safeDecimals + "f";
        System.out.println(String.format(Locale.US, format, number));
    }

    public void print(String[] lines) {
        if (lines == null) {
            return;
        }
        for (int i = 0; i < lines.length; i++) {
            System.out.println((i + 1) + ". " + lines[i]);
        }
    }

    public void print(String message, boolean uppercase) {
        if (message == null) {
            System.out.println("null");
            return;
        }
        System.out.println(uppercase ? message.toUpperCase() : message);
    }
}
