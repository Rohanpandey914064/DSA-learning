//import java.util.*;
public class Stringsbasics{
    // comparession the given string
    // T.C. O(n)
    public static void comparession(String di){
        StringBuilder line = new StringBuilder("");
        line.append(di.charAt(0));
        int count = 1;
        for(int i=1;i<di.length();i++){
            if(di.charAt(i-1)==di.charAt(i)){
                count ++;
            }else{
                if(count != 1){
                line.append(count);
                }
                count = 1;
                line.append(di.charAt(i));
            }
        }if(count !=1 ){
        line.append(count);
        }
        System.out.println(line);
    }
    // convert the first letter of every word in statement in upper letter
    // T.C. O(n)
    public static void InUpperCase(String di){
        StringBuilder line = new StringBuilder("");
        if(di.charAt(0) != ' '){
        char ch = Character.toUpperCase(di.charAt(0));
        line.append(ch);
        }else{
        char ch = Character.toUpperCase(di.charAt(1));
        line.append(ch);
        }
        for(int i=1;i<di.length();i++){
            if(di.charAt(i) ==' '&& i<di.length()-1){
                line.append(di.charAt(i));
                i++;
                line.append(Character.toUpperCase(di.charAt(i)));
            }else{
                line.append(di.charAt(i));
            }
        }
        System.out.println(line);
    }
    // find a substring 
    public static String subStrings(String name,int start,int end){
        String subString = "";
        for(int i=start;i<end;i++){
         subString += name.charAt(i);
        }
       return subString;
    }
    // to find a shortest path
    public static float shortestPath(String di){
        int x =0,y=0;
        for(int i=0;i<di.length();i++){
           char dir = di.charAt(i);
           if(dir == 'N'|| dir == 'n'){
            y++;
           }else if(dir == 'S' || dir == 's'){
            y--;
           }else if(dir =='E' || dir == 'e'){
            x++;
           }else if(dir == 'W' || dir == 'w'){
            x--;
           }else{
            System.out.println("the given word is not correct.");
            return 0f;
           }

        
        } float shortestpath =(float) Math.sqrt((Math.pow(x, 2)+Math.pow(y, 2)));
         System.out.println(shortestpath);
         return 1f;
    }
    // check string is a palindrome
    public static int palindrome(String name){
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)!=name.charAt(name.length()-1-i)){
               System.out.println("not a palindrome");
               return 1;
            }
        }
        System.out.println("this string is a palindrome.");
    return 0;
    }
    // using charAt(index number) function in string 
    public static void printLine(String name){
        for(int i=0;i<name.length();i++){
            System.out.print(name.charAt(i));
        }
    }
    public static void main(String[] args) {
      // Scanner sc = new Scanner(System.in);
       // input in string 
       //String name = sc.nextLine(); 
       // output in string 
      // System.out.println(name);
       // find length of string 
      // System.out.println("the length of the string type variabal is "+name.length());
       // concatenation in string 
       //String name = "Rohan";
       //String name2 = "pandey";
       //String FullName = name + " "+name2;
       //System.out.println(FullName);
       //printLine(FullName);
       //palindrome(name);
       //shortestPath("ns ");
       //System.out.println(subStrings("rohan is a boy", 0, 7));
       //String story = "i am rohan study in kiet group of institutions ghazibad";
       //InUpperCase(story);
       comparession("aaaabbbccd");
    }
}