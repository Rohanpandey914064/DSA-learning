import java.util.*;
public class MinAbsoluteDifference {
    public static void main(String[] args) {//T.c. O(nlogn)
        int arr1[] = {3,1,2};
        int arr2[] = {1,2,3};
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        int minAbsolute = 0;
         for (int i=0;i<arr1.length;i++){
            minAbsolute += Math.abs(arr1[i] - arr2[i]);
         }
        System.out.println("Min absolute difference " + minAbsolute);
    }
}
