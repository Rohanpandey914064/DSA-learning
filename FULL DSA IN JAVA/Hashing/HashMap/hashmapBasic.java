import java.util.*;
import java.util.HashMap;
public class hashmapBasic {
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();

        //input operation O(1)
        hm.put("India", 150);
        hm.put("china", 100);
        hm.put("Us", 50);
        System.out.println(hm);
        /* 
        //output O(1)
        System.out.println(hm.get("India"));

        //To check element is present in hashMap---  O(1)
        System.out.println(hm.containsKey("India"));

        //remove O(1)
        hm.remove("china");
        System.out.println(hm);
        
        //To clean all element 
        hm.clear();
        System.out.println(hm);*/

        //Iteration on hashMap
        Set<String> Keys = hm.keySet();
        System.out.println(Keys);

        for (String k : Keys) {
            System.out.println("Key = "+ k + ", Value = "+ hm.get(k));
        }

    }
}
