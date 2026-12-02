package arrays;

import java.util.HashSet;
import java.util.Set;

public class NandItsDoubleExist {
    static void main(String[] args) {
        int[] arr = {3,1,7,11};
        System.out.println(checkIfExist(arr));
    }

    public static boolean checkIfExist(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int j : arr) {
            if (set.contains(j * 2)) {
                return true;
            }
            if ((j % 2)==0 && set.contains(j/2)) {
                return true;
            }
            set.add(j);
        }
        return false;
    }
}
