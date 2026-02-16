public class stringBuilder {
    public static void main(String[] args) {
        StringBuilder name = new StringBuilder("");
        // T.C. O(26) but in string this is O(n^2)
        for(char ch = 'a'; ch<='z';ch++){
            name.append(ch+" ");
        }
        System.out.println(name);
    }
}
