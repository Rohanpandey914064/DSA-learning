import java.util.ArrayList; // you also use java.util.*;
import java.util.Collections;
public class BasicOfArrayList {
    //swap element in ArrayList
    public static void swap(ArrayList<Integer> list,int ind1,int ind2){
        int temp = list.get(ind1);
        list.set(ind1, list.get(ind2));
        list.set(ind2, temp);
        System.out.println(list);

    }
    //revers the ArrayList
    public static void revers(ArrayList<Integer> list){
        for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i)+" ");
        }System.out.println();
    }
    //maximum value in the ArrayList
    public static void maxvalue(ArrayList<Integer> list){
        int max = list.get(0);//max = Integer.min_value;
        int index = 0;
        for(int i=1;i<list.size();i++){
           if(list.get(i)>max){
           max = list.get(i);
           index = i;
           }
           // also write this max = Math.max(max,list.get(i));
        }
        System.out.println("the maximum value in ArrayList is "+ max);
        System.out.println("the index of this element is "+ index);
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        //add element in ArrayList
        list.add(1);//normal add element in ArrayList
        list.add(3);
        list.add(4);
        list.add(1,7);//by using this way you can add element in specifice place
        System.out.println(list);
        //to excess the element (get the element)
        int element = list.get(2);
        System.out.println(element);
        // remove element 
        list.remove(2);
        System.out.println(list);
        //set a element in specifice place
        list.set(1,8);
        System.out.println(list);
        //to check element in ArrayList or not
        System.out.println(list.contains(5));
        System.out.println(list.contains(8));
        //to find size 
        System.out.println(list.size());
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i) + " ");
        }System.out.println();
        revers(list);
        maxvalue(list);
        System.out.println(list);
        swap(list, 0, 2);
        //sorting of ArrayList
        Collections.sort(list);//ascending order
        System.out.println(list);
        Collections.sort(list,Collections.reverseOrder());//descending order
        System.out.println(list);
    }
}
