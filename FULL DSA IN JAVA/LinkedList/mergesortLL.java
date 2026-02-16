public class mergesortLL{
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

    //find mid node
    private Node midGet(Node head){
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;//mid node
    }
    //function for merge sort
    public Node mergeSort(Node head){
        if(head == null || head.next == null){
            return head;
        }

        //find midd
        Node mid = midGet(head);
        //right & left node merge sort
        Node rightNode = mid.next;
        mid.next = null;

        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightNode);

        //merge
        return merge(newLeft,newRight);

    }

    //function to merge
    public Node merge(Node head1, Node head2){
        Node newNode = new Node(-1);
        Node temp = newNode;

        while(head1 != null && head2 != null){
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2 != null){
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return newNode.next;
    }
    public static void main(String[] args) {
        mergesortLL ll = new mergesortLL();
        ll.AddFirst(3);
        ll.AddFirst(2);
        ll.AddFirst(1);
        ll.AddFirst(4);
        //ll.AddFirst(5);
        ll.print();
        head = ll.mergeSort(head);
        ll.print();
    }
}