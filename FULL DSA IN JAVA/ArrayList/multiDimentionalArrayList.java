import java.util.ArrayList;
public class multiDimentionalArrayList{
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();//main ArrayList 
        //sub ArrayList
        ArrayList<Integer> list1 = new ArrayList<>();
        //list1.add(5);
        //list1.add(4);
        //list1.add(3);
        ArrayList<Integer> list2 = new ArrayList<>();
        //list2.add(2);
        //list2.add(1);
        //list2.add(0);
        //add in main list
        /*mainList.add(list1);
        mainList.add(list2);
        System.out.println(mainList);//normal print
        for(int i=0;i<mainList.size();i++){//print
            ArrayList<Integer> currentList = mainList.get(i);
            for(int j=0; j<currentList.size();j++){
                System.out.print(currentList.get(j)+" ");
            }
            System.out.println();
        }*/
        ArrayList<Integer> list3 = new ArrayList<>();
        for(int i=1;i<=5;i++){
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
        }
        mainList.add(list1);
        mainList.add(list2);
        mainList.add(list3);
        System.out.println(mainList);
        for(int i=0;i<mainList.size();i++){//print
            ArrayList<Integer> currentList = mainList.get(i);
            for(int j=0; j<currentList.size();j++){
                System.out.print(currentList.get(j)+" ");
            }
            System.out.println();
        }

    }
}