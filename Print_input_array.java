package Array;
import java.util.*;
public class Print_input_array {

	public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter 5 numbers:");
       for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        System.out.println("You entered:");
        for (int num : arr)
        {
            System.out.print(num + " ");
        }
    }
}


		
