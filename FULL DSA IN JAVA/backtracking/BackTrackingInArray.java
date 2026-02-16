public class BackTrackingInArray{
    public static void changeArray(int arr[], int i,int value){
        //base case
        if(i==arr.length){
            print(arr);
            return;
        }
        arr[i]=value;
        changeArray(arr, i+1, value+1);//recursion
        arr[i]=arr[i]-2;//this is a backtracking 

    }
    public static void print(int arr[]) {
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }System.out.println();
    }
    public static void main(String[] args) {
        int arr[]= new int[5];
        changeArray(arr, 0, 1);
        print(arr);
    }
}