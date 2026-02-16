import java.util.ArrayList;
//stack implementation using collection framework
import java.util.Stack;
public class StackClass {

//linked list implementation
    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    static class stack{
        

    //push 
    public void push(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
        return;
    }

    //pop
    public int pop(){
        if(head == null){
            return -1;
        }

        int top = head.data;
        head = head.next;
        return top;
    }

    //peek
    public int peek(){
        if(head == null){
            return -1;
        }

        return head.data;
    }
    }

//stack implementation with Array list
    static ArrayList<Integer> list = new ArrayList<>();  
    static class stack1{
        //push
        public void push(int data){
            list.add(data);
        }

        //pop
        public int pop(){
            if(list.size() == 0){
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        //peek
        public int peek(){
            if(list.size() == 0){
                return -1;
            }
            return list.get(list.size()-1);
        }
    }
    //push at the bottom of stack
    public static void pustAtBottom(int data, Stack<Integer> s){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pustAtBottom(data, s);
        s.push(top);
        return;
    }

    //revers the stack
    public static void revers(Stack<Integer> s){
        //base case 
        if(s.isEmpty()){
            return;
        }
        int top = s.pop();
        revers(s);
        pustAtBottom(top, s);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        revers(s);
         while(!s.isEmpty()){
            System.out.println(s.pop() + " ");
        }
    }
}
