package arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SquaresOfASortedArray {
    static void main(String[] args) {
        int[] nums = {-7,-3,2,3,11};
     //   sortedSquares(nums);
        System.out.print(Arrays.toString(nums));
        System.out.print(Arrays.toString(sortedSquaresOptimised(nums)));
    }


    public static int[] sortedSquares(int[] nums) {
        for (int i=0;i< nums.length;i++){
            nums[i] = nums[i]*nums[i];
        }
        Arrays.sort(nums);
        return nums;
    }

    public static int[] sortedSquaresOptimised(int[] nums) {
        int[] resultArr = new int[nums.length];
        int left = 0;
        int right = nums.length-1;
        int i = right;
        while (left<right){

            if (Math.abs(nums[left])>Math.abs(nums[right])){
                resultArr[i] = nums[left]*nums[left];
                i--;
                left++;
            }else {
                resultArr[i] = nums[right]*nums[right];
                i--;
                right--;
            }

        }

        return resultArr;
    }

}
