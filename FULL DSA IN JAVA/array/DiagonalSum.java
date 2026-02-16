public class DiagonalSum {
    public static void transpose(int arr[][]){
      for(int j=0;j<arr[0].length;j++){
        for(int i=0;i<arr.length;i++){
          System.out.print(arr[i][j]);
        }System.out.println();
      }
    }
     public static void diagonalSum(int arr[][]){
        int firstsum = 0,secondsum=0;
        //big code
    /*for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
          if(i==j){
            firstsum += arr[i][j];
          }
        }
    }
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
          if((i+j)==arr.length-1 && i!=j){
            secondsum += arr[i][j];
          }
        }
     }*/
     //optimised code
     for(int i=0;i<arr.length;i++){
        firstsum += arr[i][i];
        if(i !=arr.length-1-i){
        secondsum += arr[i][arr.length-1-i];
        }
     }
     System.out.println("first diagonal sum is "+ firstsum);
     System.out.println("second diagonal sum is "+ secondsum);
     System.out.println("sum of diagonal sum is "+ (firstsum + secondsum));
    }
    public static void main(String[] args){
       // int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
       int arr[][] = {{1,2},{4,5},{7,8}};
        //diagonalSum(arr);
        transpose(arr);
    }
}
