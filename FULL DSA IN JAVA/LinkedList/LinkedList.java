public class LinkedList {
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
    public static int size;
    //methods

    //add a node in first position 
    public void AddFirst(int data){
        // 1st = new node create karna
        Node NewNode = new Node(data);
        size ++ ;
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

    //add node in last position 
    public void AddLast(int data){
        // 1st = new node create karna
        Node NewNode = new Node(data);
        size ++ ;
        //base case jab head null ho (means linkedList khali ho)
        if(head == null){
            head = tail = NewNode;
            return;
        }

        // 2nd = new node ko tail ke next ke equal karna
        tail.next = NewNode;

        // 3rd = tail ko new node par bhajna
        tail = NewNode;

    }

     //add node in any position 
    public void Add(int index, int data){
        if(index == 0){
            AddFirst(data);
            return;
        }
        Node NewNode = new Node(data);
        size ++;
        Node temp = head;
        int i = 0;
        while(i<index-1){
            temp = temp.next;
            i++;
        }
        NewNode.next = temp.next;
        temp.next = NewNode;
    }

    //remove a node in first position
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
        return val;
    }

    //remove a node in last position
    public int removeLast(){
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
        Node prev = head;
        for(int i=0;i<size-2;i++){
            prev = prev.next;
        }
        int val = prev.next.data;
        size --;
        prev.next = null;
        tail = prev;
        return val;
    }

    //print linked list value T.C O(n)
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

    //search element in linked list T.C O(n)
    public int IsSearch(int key){
        int i =0;
        Node temp = head;
        while(temp != null){
            if(temp.data == key){//key found
                return i;
            }
            i++;
            temp = temp.next;
        }

        //key not found
        return -1;
    }
    
    
    //search element in linked list (use recursion)
    public int helper(Node head, int key){//T.C. O(n)
        if(head == null ) {
            return -1;
        }
        if(head.data == key ) {
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx+1;
    }
    public int IsSearchR(int key){
        return helper(head , key);
    }

    //revers the linked list T.C. O(n)
    public void revers(){
        Node pre = null;
        Node curr = tail = head;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }
        head = pre; 
    }

    //find and remove nth node from end
    public void RemoveNthFromEnd(int n){
        //calculate size
        int sz = 0;
        Node temp = head;

        while(temp != null ) {
            temp = temp.next;
            sz++;
        }

        //nth point is head
        if(n == sz){
            head = head.next;
            return;
        }

        //size - n point par ho to 
        int Ispoint = sz-n;
        int i = 1;
        Node pre = head;
        while(i < Ispoint ){
            pre = pre.next;
            i++;
        }

        pre.next = pre.next.next;
        return;
    }

    //To find given linked list is palindrome
    //find mid (use Slow - Fast Approach)
    public static Node findMid(Node head){
        Node slow = head;
        Node fast = head;
        
        while(fast != null && fast.next != null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2
        }

        return slow;//slow is mid node
    }

    public boolean checkPalindrom(){
        //base case
        if(head == null || head.next == null){
            return true;
        }

        //step 1- find mid node

        Node midNode = findMid(head);

        //step 2- revers 2nd half

        Node pre = null;
        Node curr = midNode;
        Node next ;
        while (curr != null){
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }

        Node right = pre;
        Node left = head;

        //step 3- comp 1st and 2nd half node

        while (right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }

        return true;

    }

    //check linked list loop/cycle or not 
    public boolean IsCycle(){  //Floyd's cycle finding Algorithm
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
           
        }

        return false;
    }

    //remove a loop /cycle in a linked list
    public void removeCycle() {
        //detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                cycle = true;
                break;
            }
        }
        if(cycle == false){
            return;
        }

        //find meet point 
        slow = head;
        Node pre = null;
        while (fast != slow){
            pre = fast;
            slow = slow.next;
            fast = fast.next;
        }
        pre.next = null;
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.AddFirst(3);
        ll.AddFirst(2);
        ll.AddFirst(1);
        ll.AddLast(4);
        ll.AddLast(5);
    }
}
