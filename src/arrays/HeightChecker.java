package arrays;

import java.util.Arrays;

public class HeightChecker {
    public static void main(String[] args) {
        int[] heights = {1,1,4,2,1,3};
        System.out.println(heightChecker(heights));
    }

    public static int heightChecker(int[] heights) {
        int[] sortedArr = Arrays.copyOf(heights,heights.length);
        Arrays.sort(sortedArr);
        int count = 0;
        for (int i =0; i<sortedArr.length;i++){
            if (sortedArr[i]!=heights[i]){
                count++;
            }
        }
        return count;
    }
}
