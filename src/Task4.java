import java.util.Arrays;

public class Task4 {
    public static void main(String[] args) {
        Integer[] nums = {1, 2, 3, 2, 2};
        ArrayUtils.reverse(nums);
        System.out.println(Arrays.toString(nums));
        System.out.println(ArrayUtils.count(nums, 2));
        System.out.println(ArrayUtils.repeat("ab", 3));
    }
}