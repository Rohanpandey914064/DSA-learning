public class Tiles {
    public static int totalWay(int n) {
        //base
        if(n==0||n==1){
            return 1;
        }
        //for vertical
        int fnr1 = totalWay(n-1);
        //for horizontal
        int fnr2 = totalWay(n-2);
        return fnr1 + fnr2;
    }
    public static void main(String[] args) {
        System.out.println(totalWay(4));
    }
}
