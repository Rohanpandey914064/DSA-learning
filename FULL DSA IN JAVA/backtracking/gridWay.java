public class gridWay {
    public static int gridway(int i,int j,int n,int m){// T.C. O(2^(n+m))
        //base case
        if(i==n-1 || j == m-1){
            return 1;
        }else if(i==n||j==m){
            return 0;
        }
        //recursion part
        int way1 = gridway(i+1, j, n, m);//right diraction
        int way2 = gridway(i, j+1, n, m);//down diration
        return way1 + way2;
    }
    public static void main(String[] args) {
        int n = 3, m = 3;
        System.out.println(gridway(0, 0, n, m));
    }
}
