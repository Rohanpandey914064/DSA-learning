import java.util.*;
public class indianCoin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int coin[] = {2000,500,100,50,20,10,5,2,1};
        int amount = sc.nextInt();
        int count = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0;i<coin.length;i++){
            if(coin[i] <= amount){
                while(coin[i] <= amount) {
                    count ++;
                    amount -= coin[i];
                    ans.add(coin[i]);
                }
            }
        }
        System.out.println("total number of coin required = " + count);
        System.out.println(ans);
    }
}
