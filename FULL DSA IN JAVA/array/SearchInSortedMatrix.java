public class SearchInSortedMatrix {
    public static void search(int arr[][],int key){
        // find a element in top right side
        /*int i=0,j=arr.length[0]-1,off=0;
        while(i<=arr.length-1&& j>=0){
            if(key == arr[i][j]){
                off ++;
                System.out.println("element is found and the index of this key elementin the matrix is (i,j) = ("+i+","+j+")");
                break;
            }else if(key < arr[i][j]){
                j--;
            }else{
                i++;
            }
        }
        if(off == 0){
        System.out.println("element not found in this matrix.");
    }*/
        // find a element form bottem left side
         int i=arr.length -1,j=0,off=0;
        while(i>=0 && j<=arr.length-1){
            if(key == arr[i][j]){
                off ++;
                System.out.println("element is found and the index of this key elementin the matrix is (i,j) = ("+i+","+j+")");
                break;
            }else if(key < arr[i][j]){
                i--;
            }else{
                j++;
            }
        }
        if(off == 0){
        System.out.println("element not found in this matrix.");
    }
    }
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int key = 5;
        search(arr, key);
    }
}
