import java.util.*;
public class o_1_knapsack {
    //recursion approach
    public static int knapsack(int val[],int wt[] , int w, int n){
        if(w == 0 || n == 0){
            return 0;
        }
        if(wt[n-1]<=w){//vaild case
            int ans1 = val[n-1] + knapsack(val, wt, w-wt[n-1], n-1);//include
            int ans2 = knapsack(val, wt, w-wt[n-1], n-1);//exclude
            return Math.max(ans1, ans2);
        }else{//not vaild case
            return knapsack(val, wt, w-wt[n-1], n-1);
        }
    }
    //memoization approach
    public static int knapsack(int val[],int wt[] , int w, int n,int dp[][]){
        if(w == 0 || n == 0){
            return 0;
        }

        if(dp[n][w] != -1){
            return dp[n][w];
        }
        if(wt[n-1]<=w){//vaild case
            int ans1 = val[n-1] + knapsack(val, wt, w-wt[n-1], n-1,dp);//include
            int ans2 = knapsack(val, wt, w-wt[n-1], n-1,dp);//exclude
            dp[n][w] = Math.max(ans1, ans2);
            return dp[n][w];
        }else{//not vaild case
            dp[n][w] = knapsack(val, wt, w-wt[n-1], n-1,dp);
            return dp[n][w];
        }
    }

    //tabulations base
    public static int knapsack(int val[],int wt[] ,int W){
        int n = val.length;
        int dp[][] = new int[n+1][W+1];
        for(int i = 0;i<n+1;i++){//0th col
            dp[i][0] = 0;
        }
        for(int i = 0;i<W+1;i++){//0th row
            dp[0][i] = 0;
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<W+1;j++){
                int v = val[i-1];//ith item value
                int w = wt[i-1];//ith item wt
                if(w<=j){//valid
                    int inprof = v + dp[i-1][j-w];
                    int exprof = dp[i-1][j];
                    dp[i][j] = Math.max(inprof, exprof);
                }else{
                    int exprof = dp[i-1][j];
                    dp[i][j] = exprof;
                }
            }       
        }
        for(int i=0;i<n+1;i++){
            for(int j=0;j<W+1;j++){
                System.out.print(dp[i][j]+" ");
            }  System.out.println(); 
        }
    return dp[n][W];
}
    public static void main(String[] args) {
        int val[] = {15,14,10,45,30};
        int wt[] = {2,5,1,3,4};
        int W = 7;
        int dp[][] = new int[ val.length + 1 ][ W + 1 ];//only for memoization approach
        for(int i=0;i<val.length+1;i++){
            for(int j=0;j<W+1;j++){
                dp[i][j] = -1;
            }
        }
        System.out.println(knapsack(val, wt, W));
    }
}
