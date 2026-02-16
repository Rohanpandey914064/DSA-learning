import java.util.*;
public class FractionalKnapsack {
    public static void main(String[] args) {
        int wei[] = {10,20,30};
        int val[] = {60,100,120};
        int w = 50;
        int capacity = w;
        double ratioSort[][] = new double[wei.length][2];
        for(int i=0;i<wei.length;i++){
            ratioSort[i][0] = i;
            ratioSort[i][1] = val[i]/(double)wei[i];
        }
        // sort the ratio
        Arrays.sort(ratioSort, Comparator.comparingDouble(o -> o[1]));
        int value = 0;
        for(int i= ratioSort.length-1;i>=0;i--){
            int idx = (int)ratioSort[i][0];
            if(capacity >= wei[idx]){
                capacity -= wei[idx];
                value += val[idx];
            }else{
                value += (ratioSort[i][1]*capacity);
                capacity = 0;
                break;
            }
        }
        System.out.println(value);
    }
}
