//import java.util.*;
public class sorting {
    //counting sort
    public static void countSort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            largest = Math.max(arr[i],largest);
        }
        int count[] = new int[largest+1];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int j=0;
        for(int i=0;i<count.length;i++){
            while(count[i]>0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }
    //selection sort
    public static void selectionSort(int arr[]){
     for(int i=0;i<arr.length-1;i++){
        int pmin =i;
        for(int j=i+1;j<arr.length;j++){
            if(arr[pmin] > arr[j]){
                pmin = j;
            }
        }
        int temp = arr[i];
        arr[i] = arr[pmin];
        arr[pmin] = temp;

        }
    }
    //insertion sort
    public static void insertionSort(int arr[]){
        for(int i=1;i<arr.length;i++){
            int temp = arr[i],pos=i;
            for(int j=i-1;j>=0;j--){
                if(temp < arr[j]){
                arr[j+1]=arr[j];
                pos = j;
                }
            }
            arr[pos]=temp;
        }
    }
    //bubble sort
    public static void bubbleSort(int arr[]){
        int n=arr.length;
        int swap =0;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    //swaping
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap ++;
                }
            }
                if(swap ==0){
                break;
            }
        }
        System.out.println(swap);
    }
    public static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }System.out.println();
    }
    public static void main(String args[]){
       int arr[] = {5,4,1,2,3};
        countSort(arr);
       print(arr);
    }
}
