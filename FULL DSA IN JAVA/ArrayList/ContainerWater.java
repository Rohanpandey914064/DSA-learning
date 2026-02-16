import java.util.ArrayList;
public class ContainerWater {
    //brute force approch to solve container water problem T.C. O(n^2)
    public static int maxArea(ArrayList<Integer> h ){
        int maxArea =0;
        for(int i=0; i<h.size()-1; i++){
            for(int j=i+1; j<h.size(); j++){
                int height = Math.min(h.get(i),h.get(j));
                int width = j-i;
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }
    //optimised code of this problem T.C. o(n)
    public static int MaxArea(ArrayList<Integer> h ) {
        int maxArea = 0;
        int lp = 0;
        int rp = h.size()-1;
        while(lp < rp){
            int height = Math.min(h.get(lp), h.get(rp));
            int width = rp - lp;
            int area = height * width;
            maxArea = Math.max(maxArea, area);
            if(h.get(lp)<h.get(rp)){
                lp ++;
            }else{
                rp--;
            }
        }

        return maxArea;
    }
    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        //[1,8,6,2,5,4,8,3,7]
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(MaxArea(height));
    }
}
