public class DoublyLL {
    public class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    //method

    //add first place
    public void addFirst(int data){
        Node newNode = new Node(data);
        size ++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    //add last place
    public void addLast(int data){
        Node newNode = new Node(data);
        size ++;
        if(head == null){
            head = tail = newNode;
            return;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        tail = newNode;
    }
    //print
    public void print(){
        if(head == null){
            System.out.println(" Doubly linked list is empty");
            return;
        }
        for(Node temp = head; temp != null; temp = temp.next){ 
            System.out.print(temp.data + "<->");
        }
        System.out.println("null");
    }

    //remove first
    public int removeFirst(){
        //size 0 then 
        if(size == 0){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            size = 0;
            head = tail = null;
            return val;
        }
        int val = head.data;
        size --;
        head = head.next;
        head.prev = null;
        return val;
    }

    //remove last 
    public int removeLast(){
        if(head == null){
            return -1;
        }else if(head.next == null){
            Node temp = head;
            size = 0;
            head = tail = null;
            return temp.data;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }
        size --;
        int val = temp.data;
        temp.prev.next = null;
        return val;
    }

    //revers the Doubly linked list T.C. O(n)
    public void revers(){
        Node pre = null;
        Node curr = tail = head;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = pre;
            curr.prev = next;
            pre = curr;
            curr = next;
        }
        head = pre; 
    }
    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();
        dll.addFirst(2);
        dll.addFirst(1);
        dll.addLast(4);
        dll.addLast(3);
        dll.print();
        dll.print();
    }
}
