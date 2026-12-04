package arrays;

import java.util.Arrays;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }

    public static void moveZeroes(int[] nums) {
        int l = 0;
        int r = 1;
        while(l<nums.length && r<nums.length){
            if(l<r && (nums[l]==0 && nums[r]!=0)){
                nums[l]= nums[r];
                nums[r]=0;
                l++;
                r++;
            }
            if(r<nums.length && nums[r]==0){
                r++;
            }
            if(l<nums.length && nums[l]!=0){
                l++;
            }
        }
    }

}
