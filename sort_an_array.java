package Array;
import java.util.Arrays;
public class sort_an_array 
{
public static void main(String args[])
{
         int arr[]={50,25,30,55,13};
        System.out.println("The original array is: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        Arrays.sort(arr);
        System.out.println("\nThe sorted array is: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}




