import java.util.*;

public class LinkedHashSet {
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Rohan");
        cities.add("Shivam");
        cities.add("Atul");
        cities.add("Rohit");

        System.out.println(cities);
        // Linked Hash set 
        java.util.LinkedHashSet<String> lhs = new java.util.LinkedHashSet<>();
        lhs.add("Rohan");
        lhs.add("Shivam");
        lhs.add("Atul");
        lhs.add("Rohit");

        System.out.println(lhs);

        //Tree set

        TreeSet<String> st = new TreeSet<>();
        st.add("Rohan");
        st.add("Shivam");
        st.add("Atul");
        st.add("Rohit");

        System.out.println(st);
    }
}
