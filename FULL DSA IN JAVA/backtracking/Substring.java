public class Substring {
    //function of find substring 
    public static void PrSubString(String str,String ans, int i){//T.C. O(2^n * n) , S.C. O(n)
        //base case
        if(i==str.length()){
        System.out.println(ans);
            return;
        }
        //recursion
        //yes choice krta hai
        PrSubString(str, ans+str.charAt(i), i+1);
        //No choice krta hai
        PrSubString(str, ans, i+1);
    }
    public static void main(String[] args) {
        String str = "roh";
        PrSubString(str, "", 0);
    }
}
