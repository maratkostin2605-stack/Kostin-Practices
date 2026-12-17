package practice07;

public class ArraySearcher {
    public int find(int[] arr, int target) {
        return find(arr, target, 0);
    }

    public int find(int[] arr, int target, int startIndex) {
        if (arr == null || startIndex < 0 || startIndex >= arr.length) {
            return -1;
        }
        for (int i = startIndex; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public int find(String[] arr, String target) {
        return find(arr, target, false);
    }

    public int find(String[] arr, String target, boolean ignoreCase) {
        if (arr == null) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) {
                if (target == null) {
                    return i;
                }
            } else if (target != null) {
                boolean matches = ignoreCase
                        ? arr[i].equalsIgnoreCase(target)
                        : arr[i].equals(target);
                if (matches) {
                    return i;
                }
            }
        }
        return -1;
    }
}
