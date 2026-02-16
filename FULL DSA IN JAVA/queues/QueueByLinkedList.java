public class QueueByLinkedList {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class Queues{
        static Node head = null;
        static Node tail = null;


    //is empty function
    public boolean isEmpty(){
        return head == null && tail == null;
    }

    //add function(enque)
    public void add(int data){
        Node newNode = new Node(data);
        //first element adding time 
        if(head == null){
            head = tail = newNode;
        }
        
        tail.next = newNode;
        tail = newNode;
    }

    //remove function (Dequeue)
    public int remove(){
        if(isEmpty()){
            return -1;
        }
        int result = head.data;
        //last element deletion 
        if(head == tail){
            head = tail = null;
        }else{
            head = head.next;
        } 
        return result;
    }

    //peek function (front)
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return head.data;
    }
    }
    public static void main(String[] args) {
        Queues q = new Queues();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        while(!q.isEmpty()){
            System.out.println(q.remove()+" ");
        }
    }
}
