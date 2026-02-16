public class PrintLargestString {
    // find the largest string and T.C = O(x*n)
    public static void largest(String element[]) {
        String largest = element[0];
        for(int i=0;i<element.length;i++){
            if(largest.compareTo(element[i]) < 0){
             largest = element[i];
            }
        }
        System.out.println(largest);
    }
    public static void main(String[] args) {
        String element[] = {"mango","banana","apple"};
        largest(element);
    }
}
