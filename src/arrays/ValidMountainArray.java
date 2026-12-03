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

    public static boolean validMountainArrayOptimised(int[] arr) {
        if(arr.length < 3) return false;
        int l = 0;
        int r = arr.length - 1;
        while(l + 1 < arr.length - 1 && arr[l] < arr[l + 1]){
            l++;
        }
        while(r - 1 > 0 && arr[r] < arr[r - 1]) {
            r--;
        }
        return l == r;
    }

    public static void main(String[] args) {

        int[] arr = {2,1};
        System.out.println(validMountainArray(arr));
    }
}
