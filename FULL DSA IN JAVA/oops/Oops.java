public class Oops{
    public static void main (String args[]){
        //pen p1 = new pen();//created a pen object called p1
        //pen() is a constructor but we cannot make any constructor in pen class so java make a default constructor
        //p1.setColor("red");
        //System.out.println(p1.color);
        //p1.color = "rohan";
        //System.out.println(p1.color);
        student s1 = new student();
        s1.name = "rohan";
        s1.roll = 54;
        s1.mark[0]=100;
        s1.mark[1]=90;
        s1.mark[2]=80;
        student s2 = new student(s1);
        s1.mark[2]= 100;
        for(int i=0;i<3;i++){
            System.out.println(s2.mark[i]);
        }
        
    }
}
class student{
    String name;
    int roll;
    int mark[];
   /*student(student s1){//shallow copy constructor 
        mark = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.mark = s1.mark;
    }*/
    //deep copy constructor
    student(student s1){
        mark = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0;i<mark.length;i++){
            this.mark[i]=s1.mark[i];
        }
    }


    student(){// this is a constructor and it is a non parameterized constructor
        mark = new int[3];
    }
    student(String name){//parameterized constructor
        this.name = name;
        mark = new int[3];
    }
}
class bankAccount{
    public String usename;
   // private String password;//this is private no one access this its accesseble in just class 

}
class pen{
    String color;
    int tip;
    void setColor(String newColor){
        color = newColor;
    }
    void setTip(int newTip){
        tip = newTip;
    }
}