package arrays;

import java.util.Arrays;

public class RemoveElement {

    static void main(String[] args) {
      int nums[] =  {3,2,2,3};
      int val = 3;
        System.out.println(removeElement(nums,val));
        System.out.println(Arrays.toString(nums));
    }

    public static int removeElement(int[] nums, int val) {
        int count = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==val){
                count++;
            }else if(i!=0){
                nums[i-count]=nums[i];
            }

        }
        return nums.length-count;
    }

}
