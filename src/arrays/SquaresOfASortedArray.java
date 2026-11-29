package arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SquaresOfASortedArray {
    static void main(String[] args) {
        int[] nums = {-7,-3,2,3,11};
        sortedSquares(nums);
        System.out.println(Arrays.toString(nums));
    }


    public static int[] sortedSquares(int[] nums) {
        for (int i=0;i< nums.length;i++){
            nums[i] = nums[i]*nums[i];
        }
        Arrays.sort(nums);
        return nums;
    }

}
