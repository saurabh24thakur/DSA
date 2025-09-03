package college_java.array;

public class MaximumValue {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 1, 4, 11, 40, 51, 1, 15};
        System.out.println(max_(arr));
    }
    
    public static int max_(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}
