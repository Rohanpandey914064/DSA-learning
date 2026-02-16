import java.util.*;
public class MaxLengthChainOfPairs {
    public static void main(String[] args) {
        int arr[][] = {{5,24}, {39,60}, {5,28}, {27,40}, {50,90}};
        Arrays.sort(arr, Comparator.comparingDouble(o -> o[1]));
        int chainLength = 1;
        int pairEnd = arr[0][1];

        for(int i=0;i<arr.length;i++){
            if(arr[i][0] > pairEnd){
                chainLength ++;
                pairEnd = arr[i][1];
            }
        }

        System.out.println("max length chain length = " + chainLength);
    }
}
