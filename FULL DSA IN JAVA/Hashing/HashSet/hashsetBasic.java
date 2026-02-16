import java.util.*;

public class hashsetBasic {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(5);
        hs.add(1);
        hs.add(2);
        // basic oparation 
        System.out.println(hs);
        hs.remove(1);
        hs.clear();
        System.out.println(hs.contains(1));
        System.out.println(hs);

        //Iteration an hashset
        HashSet<String> cities = new HashSet<>();
        cities.add("Rohan");
        cities.add("Shivam");
        cities.add("Atul");
        //(a). using Iterators

        Iterator it = cities.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        //(b). using Enhanced for loop 
        for (String city : cities) {
            System.out.println(city);
        }

    }
}
