package arrays;

public class ValidMountainArray {
    public static boolean validMountainArray(int[] arr) {
        int i = 0;
        for (;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                return false;
            }
            if (arr[i]>arr[i+1]){
                break;
            }
        }
        if(i==0 || i==arr.length-1){
            return false;
        }
        for (;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                return false;
            }
            if (arr[i]<arr[i+1]){
                break;
            }
        }
        if (i==arr.length-1){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {

        int[] arr = {2,1};
        System.out.println(validMountainArray(arr));
    }
}
