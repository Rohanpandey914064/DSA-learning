public class zigzagLL {
    public static class Node{
        int data;
        Node next;
        
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;

    public void AddFirst(int data){
        // 1st = new node create karna
        Node NewNode = new Node(data);
        //base case jab head null ho 
        if(head == null){
            head = tail = NewNode;
            return;
        }

        // 2nd = new node ke next ko head ke equal karna
        NewNode.next = head;

        // 3rd = head ko new node par bhajna
        head = NewNode;

    }

    public void print(){
        if(head == null){
            System.out.println("linked list is empty");
            return;
        }
        for(Node temp = head; temp != null; temp = temp.next){ 
            System.out.print(temp.data + "->");
        }
        System.out.println("null");
    }

    public void zigzag(){
        //find mid
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        Node mid = slow;

        //revers 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node pre = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }
        Node left = head;
        Node right = pre;
        Node nextL , nextR;


        //zig zag merge

        while (left != null && right != null){
            nextL = left.next;//zig zag patter formation process
            left.next = right;
            nextR = right.next;
            right.next = nextL;
            left = nextL;//updation process
            right = nextR;
        }
    }
    public static void main(String[] args) {
        zigzagLL ll = new zigzagLL();
        ll.AddFirst(5);
        ll.AddFirst(4);
        ll.AddFirst(3);  
        ll.AddFirst(2);
        ll.AddFirst(1);       
        ll.print();
        ll.zigzag();
        ll.print();
    }
}
