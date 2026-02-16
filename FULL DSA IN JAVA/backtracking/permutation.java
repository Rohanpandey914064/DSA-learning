public class permutation{
    //to find permution function
    public static void PrintPermu(String str , String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //recuursion work //T.c. O(n*n!)
        for(int i=0;i<str.length();i++){
            char curr = str.charAt(i);
            String NewStr = str.substring(0, i) + str.substring(i+1);
            PrintPermu(NewStr, ans+curr);
        }
    }
    public static void main(String[] args) {
       PrintPermu("roh", ""); 
    }
}