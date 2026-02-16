import java.util.*;

public class TreeMaps {
    public static void main(String[] args) {
        TreeMap<String , Integer> tm = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        tm.put("India", 100);
        tm.put("china", 77);
        tm.put("us", 50);
        tm.put("pak", 58);

        System.out.println(tm);
    }
}