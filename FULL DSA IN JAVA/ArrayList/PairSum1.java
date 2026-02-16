import java.util.ArrayList;
public class PairSum1 {
    //brute force approich T.C. O(n^2)
    public static void pairSum(ArrayList<Integer> n ,int target ){
        for(int i=0;i<n.size()-1;i++){
            for(int j=i+1;j<n.size();j++){
                if(n.get(i)+n.get(j)==target){
                    System.out.println("The index of pair is ( "+ i + ", " + j +")");
                    return;
                }
            }
        }
        System.out.println("no pair present in this ArrayList");
    }
    // more optimized code// 2 pointer approich T.C. O(n)
     public static void PairSum(ArrayList<Integer> n ,int target ){
        int lp = 0;
        int rp = n.size()-1;
        while(lp<rp){
            if(n.get(rp)+n.get(lp)==target){
                System.out.println("pair found ( "+ lp + ", " + rp + " )");
                return;
            }else if(n.get(rp)+n.get(lp)>target){
                rp --;
            }else{
                lp ++;
            }
        }
        System.out.println("no pair");
     }
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        num.add(1);
        num.add(2);
        num.add(3);
        num.add(4);
        num.add(5);
        num.add(6);
        int target = 8;
        PairSum(num, target);
    }
}
