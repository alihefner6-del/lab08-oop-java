import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ArrayUtils {
    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static <T> void reverse(T[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }

    public static <T> int count(T[] arr, T value) {
        int total = 0;
        for (T item : arr) {
            if (Objects.equals(item, value)) {
                total++;
            }
        }
        return total;
    }

    public static <T> List<T> repeat(T value, int n) {
        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(value);
        }
        return result;
    }
}