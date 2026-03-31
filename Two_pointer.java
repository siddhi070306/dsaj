import java.util.Arrays;

public class Two_pointer {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 5, 6, 7, 10 };
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void reverse(int[] arr) {
        // Key takeaway: arr[0] gives you the value stored at index 0 (which was 2), not
        // the index itself. Always use 0 when you want to start from the beginning of
        // an array.
        // int start=arr[0]; this does not work
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    public static void swap(int[] arr, int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }

}
