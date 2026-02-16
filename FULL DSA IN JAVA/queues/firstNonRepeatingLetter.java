import java.util.*;
public class firstNonRepeatingLetter {
    public static void firstNonRepeating(String str){
        int freq[] = new int[26];
        Queue<Character> q = new LinkedList<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            freq[ch - 'a'] ++;
            q.add(ch);

            while(!q.isEmpty() && freq[q.peek() - 'a'] > 1){ //remove element in the queue tell I find 1st non repeating element
                q.remove();
            }

            if(q.isEmpty()){
                System.out.print("-1 ");
            }else{
                System.out.print(q.peek()+" ");
            }    
        }System.out.println();
    }
    public static void main(String[] args) {
        String str = "aabccxb";
        firstNonRepeating(str);
    }
}
