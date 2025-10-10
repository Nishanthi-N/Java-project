package Array;
public class left_rotate_array {
   public static void main(String[] args)
   {
       int[] a = {1, 2, 3, 4, 5, 6, 7};
       int n = a.length;

       int k = 2;
      
       k = k % n;// k > n, reduce it eg : 10%7==>3

       System.out.println("Array after rotations:");

       for (int i = k; i < n; i++) {
           System.out.print(a[i] + " ");
       }

       for (int i = 0; i < k; i++) {
           System.out.print(a[i] + " ");
       }
   }
}




