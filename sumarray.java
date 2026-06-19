public class SumArray{
    public static void main(String[] args) {
        int[] arr = {10,20,13,30,2,17};
        int sum = 0;
        for (int i = 0; i < arr.length; i++){
            sum = sum+arr[i];
        }
        System.out.println("Sum of array elements: " + sum);
    }
}