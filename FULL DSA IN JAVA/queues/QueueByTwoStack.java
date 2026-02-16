import java.util.*;
public class QueueByTwoStack {
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        //stack is empty
        public boolean isEmpty(){
            return s1.isEmpty();
        }

        //add - O(n)
        public void add(int data){
        //stack is empty
            if(s1.isEmpty()){
                s1.push(data);
                return;
            }

            //step 1st - push all value of s1 stack into s2 stack
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }

            //step 2nd - push value in s1
            s1.push(data);

            //step 3rd - push all value of s2 stack into s1 stack

            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
            return;
        }

        //remove
        public int remove(){
            //stack is empty
            if(isEmpty()){
                System.out.println("Queue empty");
                return -1;
            }
            return s1.pop();
        }

        //peek  
        public int peek(){
            //stack is empty
            if(isEmpty()){
                System.out.println("Queue empty");
                return -1;
            }
            return s1.peek();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
