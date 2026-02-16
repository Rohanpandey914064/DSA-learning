//import java.util.*;
public class arraybasics {
    /*public static int binSearch(int arr[],int key){
        int start = 0, end = arr.length-1;
        
        while(start<=end){
            int mid = (start + end)/2;
            if(arr[mid]==key){
              return mid;
            }
            if(arr[mid]<key){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;

    }*/
    /*public static int largestNumber(int arr[]){
        int max = arr[0];
        for(int i=1; i<arr.length;i++){
        if(arr[i]>max){
         max = arr[i];
            }
        }
        return max;
    }
    public static void linearsearch(String name[]){
       int count = 0;
       Scanner sc = new Scanner(System.in);
       // int key = sc.nextInt();
       String n = sc.nextLine();
        for(int i=0;i<name.length;i++){
         if(name[i]==n){
          System.out.print("key is found oyee " + i + " number index par tuhara mal hai");
          count ++;
          break;
        }
        }
        System.out.println();
        if(count == 0){
          System.out.println("element not found ");
        }
    }*/
    /*  public static int revers(int arr[]){
      int st=0,last = arr.length - 1;
    while(st < last){
        int temp = arr[st];
        arr[st] = arr[last];
        arr[last] = temp;
        st++;
        last --;
    }
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }  
    return 0;
    }*/
    public static int pair(int arr[]){
        int tp=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
               System.out.print("("+arr[i]+" , "+arr[j]+") ");
               tp++;
            }
            System.out.println();
        }
        System.out.println(tp);
        return 0;
    }
    public static int subarr(int arr[]){
       // int tp=0;
        //brute force method to find max subarray sum
        int maxsum=Integer.MIN_VALUE;
        //int minsum=Integer.MAX_VALUE;
        /*for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int sum=0;
                System.out.print("[");
              for(int k=i;k<=j;k++){
                sum += arr[k];
                System.out.print(arr[k]+" ");
               
              } tp++;System.out.print("] -> sum = "+sum);
              if(maxsum<sum){
                maxsum = sum;
              }if(minsum>sum){
                minsum = sum;
              }
              System.out.println();
            }
            System.out.println();
        }*/

        // prefix sum method to find max subarray sum
        /*int prifex[] = new int[arr.length];
            prifex[0]=arr[0];
            for(int i=1;i<arr.length;i++){
                prifex[i] = prifex[i-1]+arr[i];
            }
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
               int sum = i==0 ? prifex[j]:prifex[j]-prifex[i-1];
              tp++;
              if(maxsum<sum){
                maxsum = sum;
              }if(minsum>sum){
                minsum = sum;
              }
            }
        }*/
        //kadan's method to find max subarray sum
        int sum =0;
        for(int i =0;i<arr.length;i++){
          sum += arr[i];
          if(sum<0){
            sum =0;
          }
          maxsum = Math.max(maxsum, sum);
        }
       // System.out.println(tp);
        System.out.println("maxsum ="+ maxsum);
       // System.out.println("minsum ="+ minsum);
        return 0;
    }
    public static void main(String args[]){
      
    int arr[] = {1,-2,6,-1,3};
    //Scanner sc = new Scanner(System.in);
    subarr(arr);
    }
    
}
