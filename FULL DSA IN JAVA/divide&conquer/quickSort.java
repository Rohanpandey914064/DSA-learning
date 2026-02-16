public class quickSort {
    //quick sort function
    public static void QuickSort(int arr[],int st,int en){
        if(st>=en){
            return;
        }
        int PInd = PivodIndex(arr, st, en);
        QuickSort(arr, st, PInd-1);//left side 
        QuickSort(arr, PInd+1, en);//right side
    }
    //for pivot index 
    public static int PivodIndex(int arr[],int st,int en){
        int pivot = arr[en];
        int i = st-1;
        for(int j=st;j<=en;j++){
            if(arr[j]<pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
            i++;
                int temp = pivot;
                arr[en] = arr[i];
                arr[i] = temp;
        return i;
    }
    //print array 
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={6,3,9,5,2,8};
        QuickSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
