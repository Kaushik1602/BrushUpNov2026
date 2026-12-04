package arrays;

import java.util.Arrays;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] nums = {4,2,4,0,0,3,0,5,1,0};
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
                continue;
            }
            if(r<l || nums[r]==0){
                r++;
            }
            if(nums[l]!=0){
                l++;
            }
        }
    }
    public static void moveZeroesOptimised(int[] nums) {
        int count = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0)
                count++;
            else{
                int temp = nums[i];
                nums[i]=0;
                nums[i-count]=temp;
            }
        }
    }
}
