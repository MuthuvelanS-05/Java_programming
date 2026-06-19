public class SumofOE{
    public static void main(String[] args){
        int[] arr = {10,20,13,30,2,17};
        int evensum = 0;
        int oddsum = 0;
        for (int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                evensum += arr[i];
            }else
            oddsum += arr[i];
        }
        System.out.println("Sum of Even Numbers = " + evensum);
        System.out.println("Sum of Odd Numbers  = " + oddsum);
        
    }
}