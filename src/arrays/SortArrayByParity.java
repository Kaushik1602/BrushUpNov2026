package arrays;

import java.util.Arrays;

public class SortArrayByParity {
    public static void main(String[] args) {
        int[] nums = {3,1,2,4};
        System.out.println(Arrays.toString(sortArrayByParity(nums)));
    }
    public static int[] sortArrayByParity(int[] nums) {
        int count = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2!=0){
                count++;
            }else{
                int temp = nums[i-count];
                nums[i-count]=nums[i];
                nums[i]=temp;
            }
        }
        return nums;
    }

}
