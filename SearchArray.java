import java.util.Scanner;
public class SearchArray{
    public static void main(String[] args){
        int[] arr = {10,20,13,30,2,17};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element: ");
        int key = sc.nextInt();
        int index = -1;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == key){
                index = i;
                break;
            }
        }
        if(index != -1){
            System.out.println("Element found at " + index + "th Index");
        }else{
            System.out.println("Element not found");
        }
    }
}