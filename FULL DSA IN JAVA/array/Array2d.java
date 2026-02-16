import java.util.*;
public class Array2d {
    //for input
    public static void input(int arr[][]){
    Scanner sc = new Scanner(System.in);
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            arr[i][j] = sc.nextInt();
        }
    }
    }
    // for output
    public static void output(int arr[][]){
     for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
           System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    }
    // find element
    public static void FindElement(int arr[][],int key){
     for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            if(arr[i][j]==key){
                System.out.print("Rohan key mil gya hai. ye key index number [ "+i+","+j+" ] par thi");
            }
        }
    }
    System.out.println("key not found.");
    }
    // find maximum and minimum element
     public static void max_min(int arr[][]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
     for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            if(arr[i][j]>max){
                max = arr[i][j];
            }
            if(arr[i][j]<min){
                min = arr[i][j];
            }
        }
    }
    System.out.println("Max value is "+ max);
    System.out.println("min value is "+ min);
    }
    public static void main(String[] args) {
          int m=3,n=3;
      int arr[][] = new int[m][n];
      input(arr);
      max_min(arr);
      FindElement(arr, 5);
    }
}
