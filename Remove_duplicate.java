package Array;
public class Remove_duplicate {
    public static void main(String[] args)
 {
        int[] nums = {1, 1, 2, 2, 3, 3, 3, 4};

        System.out.print("Array after removing duplicates: ");
        System.out.print(nums[0] + " ");  

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {  
                System.out.print(nums[i] + " ");
            }
        }
    }
}




