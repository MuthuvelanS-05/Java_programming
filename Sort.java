import java.util.Arrays;

public class Sort {
    public static void main(String[] args) {
        int[] arr = {252, 114, 55, 87, 99, 345, 267, 157, 22};

        Arrays.sort(arr);

        System.out.print("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}