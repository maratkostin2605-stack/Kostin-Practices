package practice07;

import java.util.Arrays;

public class ArrayFilter {
    public int[] filter(int[] arr, int threshold) {
        if (arr == null) {
            return new int[0];
        }
        int[] temp = new int[arr.length];
        int count = 0;
        for (int value : arr) {
            if (value > threshold) {
                temp[count++] = value;
            }
        }
        return Arrays.copyOf(temp, count);
    }

    public int[] filter(int[] arr, int min, int max) {
        if (arr == null) {
            return new int[0];
        }
        int[] temp = new int[arr.length];
        int count = 0;
        for (int value : arr) {
            if (value >= min && value <= max) {
                temp[count++] = value;
            }
        }
        return Arrays.copyOf(temp, count);
    }

    public int[] filter(int[] arr, boolean keepEvens) {
        if (arr == null) {
            return new int[0];
        }
        int[] temp = new int[arr.length];
        int count = 0;
        for (int value : arr) {
            boolean matches = keepEvens ? (value % 2 == 0) : (value % 2 != 0);
            if (matches) {
                temp[count++] = value;
            }
        }
        return Arrays.copyOf(temp, count);
    }
}
