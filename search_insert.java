package Array;
public class search_insert {
    public static void main(String[] args)
{
        int[] nums = {1, 3, 5, 6};
        int target = 2; // change this to test

        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= target) {
                index = i;
                break;
            }
            index = i + 1;
        }
        System.out.println("Output = " + index);
    }
}

