import java.util.*;
public class ActivitySelection{
    public static void main(String[] args) {
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};

        //if do sorting 
        int activities[][] = new int[start.length][3];
        for(int i=0;i<start.length;i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        //to sort 2D array 
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        //ent time basic sorting
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        //st activity
        maxAct = 1;
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];

        for(int i=1;i<end.length;i++){
            if(activities[i][1] >= lastEnd) {//there are greedy algorithms work
                //Activity select
                maxAct ++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("max activity is " + maxAct );
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ ans.get(i)+" ");
        }System.out.println();
    }
}