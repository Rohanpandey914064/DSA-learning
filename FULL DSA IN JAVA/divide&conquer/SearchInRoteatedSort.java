public class SearchInRoteatedSort {
    //function for rotated sorted array
    public static int search(int arr[],int target,int st,int en){
        if(st>en){
            return -1;
        }
        int mid = st+(en-st)/2;
        //element found in mid index
        if(arr[mid]==target){
            return mid;
        }
        // element in l1 line
        if(arr[st]<=arr[mid]){
            //case a:
            if(arr[st]<= target && target<=arr[mid-1]){ //left side
                return search(arr, target, st, mid-1);
            }
            //case b:
            else{ //right side
                return search(arr, target, mid+1, en);
            }
        }
         // element in l2 line
        if(arr[mid]<=arr[en]){
            //case a:
            if(arr[mid+1]<= target && target<=arr[en]){//right side
                return search(arr, target, mid+1, en);
            }
            //case b:
            else{
                return search(arr, target, st, mid-1);
            }
        }return 0;
    }
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int target = 9;
        int targetIndex = search(arr, target, 0, arr.length-1);
        System.out.println(targetIndex);
    }
}
