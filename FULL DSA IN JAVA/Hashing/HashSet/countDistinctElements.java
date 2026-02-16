import java.util.HashSet;

public class countDistinctElements {
    public static void main(String[] args) {
        int arr[] = {1,2,3,5,6,2,1,4,3};
        HashSet<Integer> hs = new HashSet<>();

        for(int i=0;i<arr.length;i++){
            hs.add(arr[i]);
        }

        System.out.println(hs.size());

    }
}
