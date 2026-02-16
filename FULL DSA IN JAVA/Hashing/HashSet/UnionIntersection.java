import java.util.HashSet;

public class UnionIntersection{
    public static void main(String[] args) {
        int arr1[] = {7,3,9};
        int arr2[] = {6,3,9,2,4,9};
        HashSet<Integer> set = new HashSet<>();
        int n = arr1.length;
        int m = arr2.length;
        //union
        for(int i=0;i<n;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<m;i++){
            set.add(arr2[i]);
        }

        System.out.println(set.size());
        set.clear();
        //Intersection
        int count = 0;
        for(int i=0;i<n;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<m;i++){
            if(set.contains(arr2[i])){
                count ++;
                set.remove(arr2[i]);
            }
        }
        System.out.println(count);

    }
}