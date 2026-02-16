import java.util.*;
public class StackByTwoQueue {
    static class stack{
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        public boolean isEmpty(){
            return q1.isEmpty() && q2.isEmpty();
        }


        //add
        public void push(int data) {
            if(!q1.isEmpty()){
                q1.add(data);
            }else{
                q2.add(data);
            }
        }

        //remove - O(n)
        public int pop() {
            if(isEmpty()){
                System.out.println("empty stack");
                return -1;
            }
            int top = -1;
            if(!q1.isEmpty()){
                
                while(!q1.isEmpty()){
                    top = q1.remove();
                    if(q1.isEmpty()){
                        break;
                    }
                    q2.add(top);
                }
            }else{
                    while(!q2.isEmpty()){
                        top = q2.remove();
                        if(q2.isEmpty()){
                            break;
                        }
                        q1.add(top);
                    }
                }

            return top;
        }

        //peek
        public int peek(){
            if(isEmpty()){
                System.out.println("empty stack");
                return -1;
            }
            int top = -1;
            if(!q1.isEmpty()){
                
                while(!q1.isEmpty()){
                    top = q1.remove();
                    q2.add(top);
                }
            }else{
                    while(!q2.isEmpty()){
                        top = q2.remove();
                        q1.add(top);
                    }
                }

            return top;
        }
    }
    public static void main(String[] args) {
        stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }

    }
}
