public class mergeSort{
    //merge sort code
    public static void MergeSort(int arr[],int st,int en){
        //base case 
        if(st>=en){
            return;
        }
        int mid = st+(en-st)/2;
        MergeSort(arr, st, mid);//left side divide
        MergeSort(arr, mid+1, en);//right side divide
        merge(arr, st,  mid, en);//this function merge the array
    }
    //merge function
    public static void merge(int arr[],int st,int mid,int en){
        int temp[]=new int[en-st+1];
        int i=st;//index of right array 
        int j=mid+1;//index of left array 
        int k=0;//index of temp array

        while(i<=mid && j<=en){//ye merge kar dega code ko
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                k++;
                i++;
            }else{
                temp[k++]=arr[j++];
            }
        }
        while(i<=mid){//if left side ke element bach gaye ho tab 
            temp[k++]=arr[i++];
        }
        while(j<=en){//if right side ke element bach gaye ho tab 
            temp[k++]=arr[j++];
        }
        //copy all element in main array 
        for(k=0,i=st;k<temp.length;k++,i++){
            arr[i]=temp[k];
        }   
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
        MergeSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}