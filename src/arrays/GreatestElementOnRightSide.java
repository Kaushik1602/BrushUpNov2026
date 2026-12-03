package arrays;

import java.util.Arrays;

public class GreatestElementOnRightSide {
    static void main(String[] args) {
        int[] arr = {17,18,5,4,6,1};
        System.out.println(Arrays.toString(replaceElements(arr)));
    }

    public static int[] replaceElements(int[] arr) {
        int[] resultArr = new int[arr.length];
        int counter = arr.length-1;
        int max = -1;
        resultArr[counter]=max;
        while(counter>0){
            max = arr[counter]>max?arr[counter]:max;
            resultArr[--counter]=max;
        }
        return resultArr;
    }
}
