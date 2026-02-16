import java.util.*;
public class JobSequencing {
    public static class Job{
        int deadline;
        int profit;
        int id;
        public Job(int i,int d, int p ){
            id = i;
            deadline = d;
            profit = p;
        }
    }
    public static void main(String[] args) {
        int jobInf[][] ={{4,20}, {1,10}, {1,40}, {1,30}};

        ArrayList<Job> jobs = new ArrayList<>();
        for(int i=0;i<jobInf.length;i++){
            jobs.add(new Job(i,jobInf[i][0],jobInf[i][1]));
        }

        Collections.sort(jobs, (a,b) -> b.profit - a.profit);//sort the obeject
        ArrayList<Integer> ans = new ArrayList<>();
        int time = 0;
        for(int i=0;i<jobs.size();i++){
            Job curr = jobs.get(i);
            if(curr.deadline > time) {
                ans.add(curr.id);
                time ++;
            } 
        }
        System.out.println("Max jobs is " + ans.size());
        System.out.println(ans);
    }
}
