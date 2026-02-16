import java.util.*;
public class ClimbingStairs{
    //recursion base T.C. O(2^n)
    public static int ClimbingStair(int n){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        return ClimbingStair(n-1) + ClimbingStair(n-2);
    }
    //memorization base T.C. O(n)
    public static int ClimbingStair(int n,int ways[]){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(ways[n] != -1){
            return ways[n];
        }
        ways[n] = ClimbingStair(n-1,ways) + ClimbingStair(n-2,ways);
        return ways[n];
    }
    //tabulation base T.C. O(n)
    public static int ClimStairTab(int n){
        int dp[] = new int[n+1];
        dp[0] = 1;
        for(int i=1;i<n+1;i++){
            if(i-2 < 0){
                dp[i] = dp[i-1];
            }else{
                dp[i] = dp[i-1] + dp[i-2];
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int ways[] = new int[n+1];//this for memoization base function only
        Arrays.fill(ways,-1);
        System.out.println(ClimbingStair(n,ways));
        System.out.println(ClimStairTab(n));
    }
}