import java.util.HashMap;

public class ItineraryFromTickets {
    public static String getStart(HashMap<String, String> map){
        HashMap<String, String> remap = new HashMap<>();
        for(String key : map.keySet() ){
            remap.put(map.get(key), key);
        }
        for (String key : map.keySet()) {
            if(!remap.containsKey(key)){
                return key;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("chennai", "bengaluru");
        map.put("mumbai", "delhi");
        map.put("goa", "chennai");
        map.put("delhi", "goa");

        String start = getStart(map);
        System.out.print(start);
        for (String key : map.keySet()) {
            System.out.print(" -> " + map.get(start));
            start = map.get(start);
        }
        System.out.println();
    }
}
