import java.util.*;
public class HastmapImplementation {
    static class HashMap<K,V> {
        private class Node {
            K key;
            V value;

            Node(K key , V val){
                this.key = key;
                this.value = val;
            }
        }
        private int n;
        private int N;
        private LinkedList<Node> buckets[];

        private HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0;i<4;i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % N;
        }

        public int searchInLL(K key,int bi) {
            LinkedList<Node> ll = buckets[bi];
            int di = 0;
            for(int i=0;i<ll.size();i++) {
                Node node = ll.get(i);
                if(node.key.equals(key)) {
                    return di;
                }
                di ++;
            }
            return -1;
        }

        private void rehash(){
            LinkedList<Node> oldBuck[] = buckets;
            buckets = new LinkedList[N*2];
            N = 2*N;
            for(int i=0;i<buckets.length;i++) {
                buckets[i] = new LinkedList<>();
            }

            //nodes -> add in buket
            for(int i=0;i<oldBuck.length;i++) {
                LinkedList<Node> ll = oldBuck[i];
                for(int j=0; j<ll.size();j++) {
                    Node node = ll.remove();
                    put (node.key, node.value); 
                }
            }
        }
        public void put (K key , V value){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) {
                Node node = buckets[bi].get(di);
                node.value = value;
            }else {
                buckets[bi].add(new Node(key, value));
                n++;
            }
            double lambda = (double)n/N;
            if(lambda > 2.0) {
                rehash(); 
            }
        }

        public boolean containsKey(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) {//valid value
                return true;
            } else {
                return false;
            }
        }

        public V get(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) {
                Node node = buckets[bi].get(di);
                return node.value;
            }else {
                return null;
            }
        }

        public V remove(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di != -1) {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }else {
                return null;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0;i<buckets.length;i++){
                LinkedList<Node> ll = buckets[i];
                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n == 0;
        }
    }
    public static void main(String[] args) {
         HashMap<String,Integer> hm = new HashMap<>();
         hm.put("India", 100);
         hm.put("china", 100);
         hm.put("uk", 50);
         hm.put("pak", 10);

        ArrayList<String> keys = hm.keySet();
        for (String key : keys) {
            System.out.println(key);
        }

        System.out.println(hm.get("china"));
    }
}
