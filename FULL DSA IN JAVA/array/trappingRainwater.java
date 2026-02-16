public class trappingRainwater {
    public static int profit(int height[]){
        int n=height.length;
        int buyprice = Integer.MAX_VALUE;
        int max = 0;
        for (int i=0;i<n;i++) {
            if(buyprice<height[i]){
                int profit = height[i]-buyprice;
                max = Math.max(max, profit);
            }else{
                buyprice = height[i];
            }
        }
       return max; 
    }
    public static int trappingwater(int hight[]) {
        int trappingRainwater = 0;
        int leftmax[] = new int[hight.length];
        int rightmax[] = new int[hight.length];
        leftmax[0]=hight[0];
        rightmax[hight.length-1]=hight[hight.length-1];
        for(int i=1;i<hight.length;i++){
            leftmax[i]=Math.max(hight[i], leftmax[i-1]);
        }
        for(int i=hight.length-2;i>=0;i--){
           rightmax[i]=Math.max(hight[i],rightmax[i+1]);
        }
        for(int i=0;i<hight.length;i++){
         trappingRainwater +=Math.min(leftmax[i],rightmax[i]) - hight[i];
        }
        return trappingRainwater;
    }
    public static void main(String[] args) {
        int height[] = {7,1,5,3,6,4};
        System.out.println(profit(height));
    }
}
