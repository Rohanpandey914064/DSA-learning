public class TrieBasic{
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
        Node(){
            for(int i=0;i<children.length;i++){
                children[i] = null;            
            }
        }
    }
    public static Node root = new Node();

    public static void insert(String word){//T.C O(L)   L  -> length of longest word
        Node curr = root;
        for(int i=0;i<word.length();i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static boolean search(String key){
        Node curr = root;
        for(int i=0;i<key.length();i++){
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null){
                return false;
            }
            curr = curr.children[idx];
        }
        return curr.eow == true;
    }

    //word break problem
    public static boolean wordBreak(String key){
        if(key.length() == 0){
            return true;
        }
        for(int i=1; i<=key.length();i++ ){//take i = 1 because substring is not take a last index element 
            if(search(key.substring(0,i))&& wordBreak(key.substring(i))){
                return true;
            }

        }
        return false;
    }
    public static void main(String[] args) {
        String words[] = {"i", "like","sam","samsung","any","three"};
        String key = "ilikesamsung";
        for(int i=0;i<words.length;i++){
            insert(words[i]);
        }

        System.out.println(wordBreak(key));
    }
}